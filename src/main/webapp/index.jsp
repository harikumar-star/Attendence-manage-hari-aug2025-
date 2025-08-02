<!DOCTYPE html>
<html>
<head>
    <title>Details</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background: linear-gradient(to bottom, #4facfe, #00f2fe);
            color: #fff;
            text-align: center;
        }

        h1 {
            margin-top: 50px;
            font-size: 2.5rem;
            text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.2);
        }

        .container {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 20px;
            margin-top: 50px;
        }

        button {
            padding: 15px 30px;
            font-size: 1rem;
            font-weight: bold;
            border: none;
            border-radius: 8px;
            color: white;
            background-color: #007bff;
            cursor: pointer;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.2);
            transition: all 0.3s ease;
        }

        button:hover {
            background-color: #0056b3;
            transform: scale(1.05);
        }

        button:active {
            transform: scale(0.95);
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
        }

        footer {
            margin-top: 50px;
            font-size: 0.9rem;
            color: #e0e0e0;
        }
    </style>
    <script>
        function submitPostRequest(url) {
            const form = document.createElement('form');
            form.method = 'POST';
            form.action = url;
            document.body.appendChild(form);
            form.submit();
        }
    </script>
</head>
<body>
    <h1>ATTENDANCE MANAGEMENT SYSTEM</h1>
    <div class="container">
        <a href="javascript:void(0);" onclick="submitPostRequest('/admin/login/1')">
            <button>ADMIN</button>
        </a>
        <a href="javascript:void(0);" onclick="submitPostRequest('/faculty/login/2')">
            <button>FACULTY</button>
        </a>
        <a href="javascript:void(0);" onclick="submitPostRequest('/student/login/3')">
            <button>STUDENT</button>
        </a>
    </div>
    <footer>&copy; 2025 Attendance Management System. All Rights Reserved.</footer>
</body>
</html>