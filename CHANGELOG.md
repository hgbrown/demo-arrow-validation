# Changelog

All notable changes to this project are documented here.

## [1.0.0] - 2026-08-24

### Added

- Added the BlogPost domain model with BlogPostId, Title, Content and AuthorId value classes.
- Added validated aggregate construction through BlogPost.validateThenCreate.
- Added typed domain validation errors using Arrow Either.
- Added accumulated validation for missing and blank required fields.
- Added context-parameter-based validation helpers using Arrow Raise.
- Added @ConsistentCopyVisibility to keep the generated copy() method from bypassing the private constructor.
- Added unit tests covering valid construction, accumulated failures and constructor/copy visibility.
