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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcContactMandantGroupEO}
 * </p>
 * <p>
 * Description: Contact mandant group EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcContactMandantGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CONTACT_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CONTACT_MANDANT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CONTACT_MANDANT_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId contactMandantGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.PEUGEOT_CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.PEUGEOT_CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.PEUGEOT_CONTACT_ID_NULLABLE)
	private BCcContactEO peugeotContact;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CITROEN_CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CITROEN_CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.CITROEN_CONTACT_ID_NULLABLE)
	private BCcContactEO citroenContact;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.DS_CONTACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.DS_CONTACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_MANDANT_GROUP_ENTITY.DS_CONTACT_ID_NULLABLE)
	private BCcContactEO dsContact;

	/**
	 * Constructs {@link BCcContactMandantGroupEO}
	 */
	public BCcContactMandantGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getContactMandantGroupId();
	}

	/**
	 * @return the contactMandantGroupId
	 */
	public BCcDataId getContactMandantGroupId() {
		return contactMandantGroupId;
	}

	/**
	 * @return the peugeotContact
	 */
	public BCcContactEO getPeugeotContact() {
		return peugeotContact;
	}

	/**
	 * @param aPeugeotContact the peugeotContact to set
	 */
	public void setPeugeotContact(BCcContactEO aPeugeotContact) {
		peugeotContact = aPeugeotContact;
	}

	/**
	 * @return the citroenContact
	 */
	public BCcContactEO getCitroenContact() {
		return citroenContact;
	}

	/**
	 * @param aCitroenContact the citroenContact to set
	 */
	public void setCitroenContact(BCcContactEO aCitroenContact) {
		citroenContact = aCitroenContact;
	}

	/**
	 * @return the dsContact
	 */
	public BCcContactEO getDsContact() {
		return dsContact;
	}

	/**
	 * @param aDsContact the dsContact to set
	 */
	public void setDsContact(BCcContactEO aDsContact) {
		dsContact = aDsContact;
	}

}
