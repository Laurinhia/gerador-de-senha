const passwordDisplay = document.getElementById('passwordDisplay');
const lengthSlider = document.getElementById('length');
const lengthValue = document.getElementById('lengthValue');
const includeUppercase = document.getElementById('includeUppercase');
const includeLowercase = document.getElementById('includeLowercase');
const includeNumbers = document.getElementById('includeNumbers');
const includeSymbols = document.getElementById('includeSymbols');
const generateBtn = document.getElementById('generateBtn');

const upperCaseChars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';
const lowerCaseChars = 'abcdefghijklmnopqrstuvwxyz';
const numberChars = '0123456789';
const symbolChars = '!@#$%^&*()_+{}:"<>?|[];\',./`~';

lengthSlider.addEventListener('input', () => {
  lengthValue.textContent = lengthSlider.value;
});

function generatePassword() {
  let charPool = '';
  if(includeUppercase.checked) charPool += upperCaseChars;
  if(includeLowercase.checked) charPool += lowerCaseChars;
  if(includeNumbers.checked) charPool += numberChars;
  if(includeSymbols.checked) charPool += symbolChars;

  if(!charPool) {
    alert('Por favor, selecione ao menos uma opção para gerar a senha!');
    return '';
  }

  let password = '';
  for(let i = 0; i < lengthSlider.value; i++) {
    const randomIndex = Math.floor(Math.random() * charPool.length);
    password += charPool[randomIndex];
  }
  return password;
}

generateBtn.addEventListener('click', () => {
  const pwd = generatePassword();
  passwordDisplay.value = pwd;
});

function copyPassword() {
  if(!passwordDisplay.value) return;
  passwordDisplay.select();
  passwordDisplay.setSelectionRange(0, 99999); // Para mobile
  document.execCommand('copy');
  alert('Senha copiada para a área de transferência!');
}

// Gera uma senha inicial ao carregar a página
window.onload = () => {
  generateBtn.click();
};
