begin transaction;

DELETE
from dcu_customer_selection_member;

DELETE
from dcu_customer_selection;

DELETE
from dcu_customer_user;

DELETE
from dsy_news_document;

DELETE
from dsy_news_user_role;

DELETE
from dsy_news;

DELETE
from dsy_system_contact_person;

rollback;