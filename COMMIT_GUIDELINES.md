# 🚀 Git Commit Guidelines

This document provides guidelines for writing consistent and meaningful commit messages for the Blood Donation project.

## 📝 Commit Message Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### **Types**
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation changes
- `style`: Code style changes (formatting, etc.)
- `refactor`: Code refactoring
- `test`: Adding or updating tests
- `chore`: Maintenance tasks

### **Scopes**
- `models`: Data models and schemas
- `ui`: User interface components
- `auth`: Authentication functionality
- `maps`: Maps and location features
- `notifications`: Notification system
- `firebase`: Firebase integration
- `utils`: Utility functions
- `docs`: Documentation

## 📋 Recommended Commit Sequence

### **Initial Restructuring Commits**

```bash
# 1. Add comprehensive documentation
git add README.md PROJECT_STRUCTURE.md CHANGELOG.md
git commit -m "docs: add comprehensive project documentation

- Add detailed README with features, tech stack, and setup
- Add PROJECT_STRUCTURE.md explaining code organization  
- Add CHANGELOG.md for version tracking
- Include installation instructions and contribution guidelines"

# 2. Restructure data models
git add app/src/main/java/com/example/blooddonation/models/
git commit -m "refactor(models): reorganize data models into separate package

- Move Donor, Request, Hospital models to models/ package
- Add enhanced Donation model with status tracking
- Add BloodGroup compatibility logic and validation
- Add Notification system models with preferences
- Improve model documentation and field descriptions"

# 3. Add utility classes
git add app/src/main/java/com/example/blooddonation/utils/
git commit -m "feat(utils): add location and datetime utility classes

- Add LocationUtils for distance calculations and proximity checks
- Add DateTimeUtils for date formatting and eligibility tracking
- Implement 56-day donation gap rule validation
- Add relative time formatting and age calculation"

# 4. Update gitignore and project config
git add .gitignore
git commit -m "chore: enhance gitignore with comprehensive exclusions

- Add build artifacts and generated files
- Exclude IDE specific files and caches
- Add entries for secrets and API keys
- Include OS specific file exclusions"

# 5. Update existing files to use new structure (if needed)
git add app/src/main/java/com/example/blooddonation/ui/
git commit -m "refactor(ui): update imports to use new model structure

- Update import statements to reference models/ package
- Maintain backward compatibility during transition
- Update FirebaseHelper to use new model structure"
```

## 🎯 Example Commit Messages

### **Good Examples**
```bash
feat(auth): implement biometric authentication
fix(maps): resolve location permission crash on Android 13
docs(readme): add screenshots and usage examples
refactor(models): extract blood compatibility logic to separate class
style(ui): apply consistent Material 3 theming
test(utils): add unit tests for LocationUtils distance calculations
```

### **Bad Examples**
```bash
update stuff
fix bug
changes
wip
...
```

## 📊 Commit Frequency Guidelines

- **Small, focused commits** are better than large ones
- **Commit related changes together** 
- **Write clear commit messages** that explain the "why"
- **Test before committing** to ensure functionality works

## 🔄 Branch Strategy

```bash
# Feature development
git checkout -b feature/blood-compatibility-matching
git checkout -b feature/emergency-notifications
git checkout -b feature/offline-support

# Bug fixes
git checkout -b fix/location-permission-crash
git checkout -b fix/notification-not-showing

# Documentation updates
git checkout -b docs/api-documentation
git checkout -b docs/user-guide
```

## 📋 Pre-commit Checklist

- [ ] Code compiles without errors
- [ ] All tests pass
- [ ] Code follows project conventions
- [ ] Commit message follows guidelines
- [ ] Changes are focused and related
- [ ] Documentation updated if needed

## 🏷️ Tagging Releases

```bash
# Create and push tags for releases
git tag -a v1.0.0 -m "Initial release with core blood donation features"
git tag -a v1.1.0 -m "Add enhanced models and project restructuring"
git push origin --tags
```

---

**Remember**: Good commit messages help future contributors (including yourself) understand the project's evolution and make debugging easier!
