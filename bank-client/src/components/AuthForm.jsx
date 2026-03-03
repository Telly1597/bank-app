import { useState } from "react";

export default function AuthForm() {
  const [isLogin, setIsLogin] = useState(true);

  const containerStyle = {
    height: "100vh",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    backgroundColor: "#f5f7fa",
    fontFamily: "Arial, Helvetica, sans-serif"
  };

  const cardStyle = {
    width: "400px",
    background: "white",
    padding: "35px",
    borderRadius: "12px",
    boxShadow: "0 8px 20px rgba(0,0,0,0.08)"
  };

  const tabsContainerStyle = {
    display: "flex",
    marginBottom: "20px"
  };

  const tabStyle = (active) => ({
    flex: 1,
    padding: "12px",
    border: "none",
    background: "none",
    cursor: "pointer",
    fontSize: "16px",
    fontWeight: active ? "bold" : "normal",
    borderBottom: active ? "2px solid #2563eb" : "2px solid transparent",
    color: active ? "#2563eb" : "#555",
    transition: "0.3s"
  });

  const inputStyle = {
    width: "100%",
    padding: "10px",
    marginBottom: "15px",
    borderRadius: "8px",
    border: "1px solid #ddd",
    fontSize: "14px"
  };

  const buttonStyle = {
    width: "100%",
    padding: "12px",
    backgroundColor: "#2563eb",
    color: "white",
    border: "none",
    borderRadius: "8px",
    cursor: "pointer",
    fontWeight: "bold",
    fontSize: "16px",
    transition: "0.2s"
  };

  return (
    <div style={containerStyle}>
      <div style={cardStyle}>
        {/* Tabs */}
        <div style={tabsContainerStyle}>
          <button
            style={tabStyle(isLogin)}
            onClick={() => setIsLogin(true)}
          >
            Login
          </button>
          <button
            style={tabStyle(!isLogin)}
            onClick={() => setIsLogin(false)}
          >
            Sign Up
          </button>
        </div>

        {/* Form */}
        <form>
          {!isLogin && (
            <>
              <input type="text" placeholder="First Name" style={inputStyle} />
              <input type="text" placeholder="Last Name" style={inputStyle} />
            </>
          )}

          <input type="email" placeholder="Email" style={inputStyle} />
          <input type="password" placeholder="Password" style={inputStyle} />

          <button
            type="button"
            style={{
              ...buttonStyle,
              backgroundColor: isLogin ? "#2563eb" : "#10b981"
            }}
          >
            {isLogin ? "Login" : "Create Account"}
          </button>
        </form>
      </div>
    </div>
  );
}