export const PASSWORD_PATTERN = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{6,}$/;
export const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
export const PHONE_PATTERN = /^\+?[1-9]\d{7,14}$/;

export function validatePassword(password) {
  if (!password) return 'Password is required';
  if (!PASSWORD_PATTERN.test(password)) {
    return 'Password must be at least 6 characters and include an uppercase letter, a lowercase letter, and a digit';
  }
  return null;
}

export function validateEmail(email) {
  if (!email) return null;
  return EMAIL_PATTERN.test(email) ? null : 'Email format is invalid';
}

export function validatePhone(phone) {
  if (!phone) return null;
  return PHONE_PATTERN.test(phone) ? null : 'Phone number format is invalid';
}
