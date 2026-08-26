import React from 'react';
import {FcGoogle} from "react-icons/fc";
import {FaGithub} from "react-icons/fa";

export default function Home() {

    const googleLogin = () => {
        window.location.href = 'http://localhost:8080/oauth2/authorization/google';
    };

    const githubLogin = () => {
        window.location.href = 'http://localhost:8080/oauth2/authorization/github';
    };

    // Style object for centering content
    const centerStyle = {
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
        justifyContent: 'center',
        height: '100vh',
    };

  return (
    <div style={centerStyle}>
      <h2>Welcome to the OAuth Demo</h2>
        <button onClick={googleLogin}
                style={{margin: '10px', fontSize: '16px', padding: '10px 20px'}}
        >
            <FcGoogle />Login with Google
        </button>
        <button onClick={githubLogin}
                style={{margin: '10px', fontSize: '16px', padding: '10px 20px'}}
        >
            <FaGithub /> Login with GitHub
        </button>
    </div>
  );
}