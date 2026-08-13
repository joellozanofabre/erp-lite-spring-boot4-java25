/* global use */
// MongoDB Playground
// Use Ctrl+Space inside a snippet or a string literal to trigger completions.

// The current database to use.
use("erp_catalog_db");
db.audit_logs.find().limit(2).pretty()
db.catalogs.find().limit(2).pretty()
db.product_documents.find().limit(2).pretty()

