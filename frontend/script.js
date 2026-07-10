const API = "http://localhost:8080";

async function executeCommand(type){

    document.getElementById("commandName").innerHTML = type;
    document.getElementById("result").innerHTML = "Loading...";

    try{

        const response = await fetch(`${API}/command/${type}`);

        const data = await response.text();

        document.getElementById("result").innerHTML = data;

    }

    catch(error){

        document.getElementById("result").innerHTML = "Unable to connect to Spring Boot Server.";
    }

}