package com.bcpraha.prj.psafs.dal.eo.contact;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcContactProtocolEO}
 * </p>
 * <p>
 * Description: Contact protocol EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:56:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.SEQUENCE_NAME)
})
public class BCcContactProtocolEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_PROTOCOL_ID_NULLABLE, unique = true)
	private BCcDataId contactProtocolId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.CONTACT_ID_NULLABLE)
	private BCcContactEO contact;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.KEYWORD_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.KEYWORD_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.KEYWORD_LENGTH)
	private String keyword;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DECISION_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DECISION_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DECISION_LENGTH)
	private String decision;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.RESPONSIBILITY_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.RESPONSIBILITY_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.RESPONSIBILITY_LENGTH)
	private String responsibility;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DEADLINE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DEADLINE_NULLABLE, length = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.DEADLINE_LENGTH)
	private String deadline;

	@Column(name = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_PROTOCOL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcContactProtocolEO}
	 */
	public BCcContactProtocolEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getContactProtocolId();
	}

	/**
	 * @return the contactProtocolId
	 */
	public BCcDataId getContactProtocolId() {
		return contactProtocolId;
	}

	/**
	 * @return the contact
	 */
	public BCcContactEO getContact() {
		return contact;
	}

	/**
	 * @param aContact the contact to set
	 */
	public void setContact(BCcContactEO aContact) {
		contact = aContact;
	}

	/**
	 * @return the keyword
	 */
	public String getKeyword() {
		return keyword;
	}

	/**
	 * @param aKeyword the keyword to set
	 */
	public void setKeyword(String aKeyword) {
		keyword = aKeyword;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * @return the decision
	 */
	public String getDecision() {
		return decision;
	}

	/**
	 * @param aDecision the decision to set
	 */
	public void setDecision(String aDecision) {
		decision = aDecision;
	}

	/**
	 * @return the responsibility
	 */
	public String getResponsibility() {
		return responsibility;
	}

	/**
	 * @param aResponsibility the responsibility to set
	 */
	public void setResponsibility(String aResponsibility) {
		responsibility = aResponsibility;
	}

	/**
	 * @return the deadline
	 */
	public String getDeadline() {
		return deadline;
	}

	/**
	 * @param aDeadline the deadline to set
	 */
	public void setDeadline(String aDeadline) {
		deadline = aDeadline;
	}

	/**
	 * @return the sortOrder
	 */
	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
