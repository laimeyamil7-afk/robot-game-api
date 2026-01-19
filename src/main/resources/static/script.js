createMap();

async function createMap() {
    console.log("=== CREATE MAP INICIADO ===");
    
    await refreshRobot();

    try {
        let obstacleResponse = await fetch('/api/obstacle/', {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        console.log("Obstáculos status:", obstacleResponse.status);
        let obstaclesJson = await obstacleResponse.json();
        console.log("Obstáculos recibidos:", obstaclesJson.length, "obstáculos");
        
        obstaclesJson.forEach(obstacleJson => {
            createRock(obstacleJson.x, obstacleJson.y);
        });
    } catch (error) {
        console.error('Error obteniendo obstáculos:', error);
    }
    
    console.log("=== CREATE MAP FINALIZADO ===");
}

async function refreshRobot() {
    console.log("=== REFRESH ROBOT INICIADO ===");
    
    try {
        let robotResponse = await fetch('/api/robot/', {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        console.log("Status de respuesta:", robotResponse.status);
        console.log("OK?", robotResponse.ok);
        
        let robotJson = await robotResponse.json();
        console.log("Datos del robot recibidos:", robotJson);
        
        // Verifica los valores específicos
        console.log("x:", robotJson.x, "y:", robotJson.y, "direction:", robotJson.direction);
        
        moveRobot(robotJson.x, robotJson.y, robotJson.direction);
    } catch (error) {
        console.error('Error en refreshRobot:', error);
        console.error('Stack trace:', error.stack);
        // Posición por defecto
        moveRobot(0, 0, "NORTH");
    }
    
    console.log("=== REFRESH ROBOT FINALIZADO ===");
}

function moveRobot(x, y, direction) {
    const robot = document.getElementById("robot");
    const container = document.getElementById("container");

    const containerWidth = container.offsetWidth;
    const containerHeight = container.offsetHeight;

    const percentX = (x / 100) * 100;  
    const percentY = (y / 100) * 100;

    robot.style.left = percentX + '%';
    robot.style.top = percentY + '%';
    
    let rotation = 0;
    switch(direction) {
        case "NORTH": rotation = 0; break;
        case "EAST":  rotation = 90; break;
        case "SOUTH": rotation = 180; break;
        case "WEST":  rotation = 270; break;
    }
    robot.style.transform = `rotate(${rotation}deg)`;
}

function createRock(x, y) {
    var rock = document.createElement("img");
    rock.setAttribute("src", "images/rock.png");
    rock.setAttribute("class", "rock");
    var container = document.getElementById("container");
    container.appendChild(rock);

    const gridSize = 50;
    const percentX = (x / gridSize) * 100;
    const percentY = (y / gridSize) * 100;
    
    rock.style.left = percentX + '%';
    rock.style.top = percentY + '%';
}

function clickBtnRotateLeft() {
    sendCommand("L");
}

function clickBtnRotateRight() {
    sendCommand("R");
}

async function clickBtnMoveForward() {
    sendCommand("F");
}

function clickBtnMoveBack() {
    sendCommand("B");
}

async function sendCommand(command) {
    console.log("Enviando comando:", command);
    
    let requestBody = {
        "commands": [command]
    };

    await fetch('/api/robot/command/', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(requestBody)
    });

    console.log("Comando enviado, refrescando robot...");
    
    setTimeout(async () => {
        await refreshRobot();
    }, 50);
}

// Manejo global de errores
window.addEventListener('error', function(event) {
    console.error('Error global:', event.error);
    console.error('En archivo:', event.filename);
    console.error('Línea:', event.lineno);
});

// También para promesas no manejadas
window.addEventListener('unhandledrejection', function(event) {
    console.error('Promesa rechazada no manejada:', event.reason);
});

