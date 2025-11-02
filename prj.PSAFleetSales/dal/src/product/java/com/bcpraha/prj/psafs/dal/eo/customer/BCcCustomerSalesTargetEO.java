package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSalesTargetEO}
 * </p>
 * <p>
 * Description: Customer sales target EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 23.11.2016 13:31:58
 * @version $Rev: 100 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerSalesTargetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_SALES_TARGET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_SALES_TARGET_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_SALES_TARGET_ID_NULLABLE, unique = true)
	private BCcDataId customerSalesTargetId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.MONTH_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.MONTH_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.MONTH_NULLABLE)
	private Integer month;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SALES_TARGET_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SALES_TARGET_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SALES_TARGET_NULLABLE)
	private Integer salesTarget;

	/**
	 * Constructs {@link BCcCustomerSalesTargetEO}
	 */
	public BCcCustomerSalesTargetEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerSalesTargetId();
	}

	/**
	 * @return the cusotmerSalesTargetId
	 */
	public BCcDataId getCustomerSalesTargetId() {
		return customerSalesTargetId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year to set
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the month
	 */
	public Integer getMonth() {
		return month;
	}

	/**
	 * @param aMonth the month to set
	 */
	public void setMonth(Integer aMonth) {
		month = aMonth;
	}

	/**
	 * @return the salesTarget
	 */
	public Integer getSalesTarget() {
		return salesTarget;
	}

	/**
	 * @param aSalesTarget the salesTarget to set
	 */
	public void setSalesTarget(Integer aSalesTarget) {
		salesTarget = aSalesTarget;
	}

}
