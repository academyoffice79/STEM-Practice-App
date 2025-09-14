let currentAnswer = "";

async function getRandomQuestion() {
    const response = await fetch("http://127.0.0.1:8080/api/questions/random"); // no localhost needed
    const question = await response.json();

    document.getElementById("question").innerText = question.text;
    document.getElementById("answer").innerText = "";
    document.getElementById("showAnswerBtn").style.display = "inline-block";

    currentAnswer = question.answer;
}

function showAnswer() {
    document.getElementById("answer").innerText = currentAnswer;
    document.getElementById("showAnswerBtn").style.display = "none";
}
