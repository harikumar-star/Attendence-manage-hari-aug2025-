package com.attendence.DbConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.DriverManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConnectionPool {

	private List<Connection> connectionPool;
	private int activeConnections;
	private String url;
	private String username;
	private String password;
	private int maxPoolSize;

	public ConnectionPool(@Value("${spring.datasource.url}") String url,
			@Value("${spring.datasource.username}") String username,
			@Value("${spring.datasource.password}") String password,
			@Value("${spring.datasource.max-pool-size}") int poolSize) {
		this.url = url;
		this.username = username;
		this.password = password;
		this.maxPoolSize = poolSize;
		this.connectionPool = new ArrayList<>();
		this.activeConnections = 0;

		initializePool();
	}

	private Connection createConnection() {
		try {
			return DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			throw new RuntimeException("Error creating connection", e);
		}
	}

	private void initializePool() {
		for (int i = 0; i < maxPoolSize; i++) {
			connectionPool.add(createConnection());
		}
	}

	public synchronized Connection getConnection() throws InterruptedException {
		while (connectionPool.isEmpty()) {
			wait();
		}
		Connection connection = connectionPool.remove(connectionPool.size() - 1);
		activeConnections++;
		return connection;
	}

	public synchronized void releaseConnection(Connection connection) {
		connectionPool.add(connection);
		activeConnections--;
		notifyAll();
	}

	public synchronized void shutdown() {
		for (Connection connection : connectionPool) {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		connectionPool.clear();
	}

	public synchronized int getActiveConnections() {
		return activeConnections;
	}

	public synchronized int getAvailableConnections() {
		return connectionPool.size();
	}

}
