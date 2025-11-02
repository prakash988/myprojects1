package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionEO}
 * </p>
 * <p>
 * Description: Customer selection EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.8.2014 23:08:58
 * @version $Rev: 1321 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerSelectionEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_NULLABLE, unique = true)
	private BCcDataId customerSelectionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_LENGTH)
	private String customerSelectionName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_BY_NULLABLE)
	private BCcUserEO exportedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.EXPORTED_AT_NULLABLE)
	private Date exportedAt;

	/**
	 * Constructs {@link BCcCustomerSelectionEO}
	 */
	public BCcCustomerSelectionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerSelectionId();
	}

	/**
	 * @return the customerSelectionId
	 */
	public BCcDataId getCustomerSelectionId() {
		return customerSelectionId;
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

	/**
	 * @return the customerSelectionName
	 */
	public String getCustomerSelectionName() {
		return customerSelectionName;
	}

	/**
	 * @param aCustomerSelectionName the customerSelectionName to set
	 */
	public void setCustomerSelectionName(String aCustomerSelectionName) {
		customerSelectionName = aCustomerSelectionName;
	}

	/**
	 * @return the exportedBy
	 */
	public BCcUserEO getExportedBy() {
		return exportedBy;
	}

	/**
	 * @param aExportedBy the exportedBy to set
	 */
	public void setExportedBy(BCcUserEO aExportedBy) {
		exportedBy = aExportedBy;
	}

	/**
	 * @return the exportedAt
	 */
	public Date getExportedAt() {
		return exportedAt;
	}

	/**
	 * @param aExportedAt the exportedAt to set
	 */
	public void setExportedAt(Date aExportedAt) {
		exportedAt = aExportedAt;
	}

}
