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
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcContactCategoryEO}</p>
 * <p>Description: Contact category EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 19:17:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcContactCategoryEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId contactCategoryId;

	@Column(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_CODE_LENGTH)
	private String contactCategoryCode;
	
	@Column(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.CONTACT_CATEGORY_NAME_LENGTH)
	private String contactCategoryName;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.IS_DEALER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.IS_DEALER_CATEGORY_NULLABLE)
	private boolean dealerCategory;

	@Column(name = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.IS_CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.DCO_CONTACT_CATEGORY_ENTITY.IS_CUSTOMER_CATEGORY_NULLABLE)
	private boolean customerCategory;
	
	
	/**
	 * Constructs {@link BCcContactCategoryEO}
	 */
	public BCcContactCategoryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getContactCategoryId();
	}
	
	@Override
	public BCcDataId getItemId() {
		return getContactCategoryId();
	}

	@Override
	public String getItemCode() {
		return getContactCategoryCode();
	}

	@Override
	public String getItemName() {
		return getContactCategoryName();
	}

	/**
	 * @return the contactCategoryId
	 */
	public BCcDataId getContactCategoryId() {
		return contactCategoryId;
	}
	
	/**
	 * @return the contactCategoryCode
	 */
	public String getContactCategoryCode() {
		return contactCategoryCode;
	}
	
	/**
	 * @param aContactCategoryCode the contactCategoryCode to set
	 */
	public void setContactCategoryCode(String aContactCategoryCode) {
		contactCategoryCode = aContactCategoryCode;
	}

	
	/**
	 * @return the contactCategoryName
	 */
	public String getContactCategoryName() {
		return contactCategoryName;
	}
	
	/**
	 * @param aContactCategoryName the contactCategoryName to set
	 */
	public void setContactCategoryName(String aContactCategoryName) {
		contactCategoryName = aContactCategoryName;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	
	/**
	 * @return the dealerCategory
	 */
	public boolean isDealerCategory() {
		return dealerCategory;
	}
	
	/**
	 * @param aDealerCategory the dealerCategory to set
	 */
	public void setDealerCategory(boolean aDealerCategory) {
		dealerCategory = aDealerCategory;
	}

	
	/**
	 * @return the customerCategory
	 */
	public boolean isCustomerCategory() {
		return customerCategory;
	}
	
	/**
	 * @param aCustomerCategory the customerCategory to set
	 */
	public void setCustomerCategory(boolean aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}	

	
	
}
