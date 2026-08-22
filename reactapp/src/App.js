import React, { useEffect, useState } from "react";
import { getSessions, createSession } from "./services/api";
import WhiteboardCanvas from "./components/WhiteboardCanvas";
import CollaboratorList from "./components/CollaboratorList";

function App() {
    const [sessions, setSessions] = useState([]);
    const [sessionName, setSessionName] = useState("");
    const [joinedSession, setJoinedSession] = useState(null);

    const loadSessions = async () => {
        try {
            const data = await getSessions();
            setSessions(data || []);
            } catch (error) {
            console.error("Error fetching sessions:", error);
            }
        };

        useEffect(() => {
            loadSessions();
        }, []);

        const handleCreateSession = async () => {
            if (!sessionName.trim()) {
            return;
            }

            try {
                await createSession({
                    sessionName: sessionName
                });

                setSessionName("");
                await loadSessions();
            } catch (error) {
                console.error("Error creating session:", error);
                }
            };

            const handleJoinSession = (session) => {
                setJoinedSession(session);
            };

            return (
                <div className="app">
                    <h1>Online Whiteboard Collaboration Tool</h1>

                    {!joinedSession && (
                        <>
                        <div className="session-form">
                            <input
                            type="text"
                            placeholder="Enter session name"
                            value={sessionName}
                            onChange={(event) =>
                            setSessionName(event.target.value)
                        }
                        />
                        
                        <button onClick={handleCreateSession}>
                            Create Session
                            </button>
                            </div>
                            
                            <div className="sessions">
                                <h2>Available Sessions</h2>
                                
                                {sessions.map((session, index) => (
                                    <div
                                    className="session-item"
                                    key={session.id || index}
                                    >
                                        <span>
                                            {session.sessionName || session.name}
                                            </span>

                                            <button
                                            onClick={() =>
                                            handleJoinSession(session)
                                        }
                                        >
                                            Join
                                            </button>
                                            </div>
                                        ))}
                                        </div>
                                        </>
                                    )}
                                    
                                    {joinedSession && (
                                        <div className="whiteboard-section">
                                            <h2>
                                            Joined Session:{" "}
                                            {joinedSession.sessionName || joinedSession.name}
                                            </h2>

                                            <WhiteboardCanvas />

                                            <CollaboratorList collaborators={[]} />
                                            </div>
                                            )}
                                            </div>
            );
                                    }

                                    export default App;
                                    