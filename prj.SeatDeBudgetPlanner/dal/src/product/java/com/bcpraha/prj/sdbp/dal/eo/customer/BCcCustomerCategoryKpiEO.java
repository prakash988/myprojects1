package com.bcpraha.prj.sdbp.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryKpiEO}
 * </p>
 * <p>
 * Description: Customer category KPI entity object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/1/2023 1:47 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryKpiEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	private BCcDataId customerCategoryKpiId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_CODE_NULLABLE)
	private String kpiCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.KPI_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	private String kpiName;

	/**
	 * Constructs{@link BCcCustomerCategoryKpiEO}
	 */
	public BCcCustomerCategoryKpiEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryKpiId();
	}

	/**
	 * @return the customerCategoryKpiId
	 */
	public BCcDataId getCustomerCategoryKpiId() {
		return customerCategoryKpiId;
	}

	/**
	 * @return the kpiCode
	 */
	public String getKpiCode() {
		return kpiCode;
	}

	/**
	 * @param aKpiCode the kpiCode
	 */
	public void setKpiCode(String aKpiCode) {
		kpiCode = aKpiCode;
	}

	/**
	 * @return the kpiName
	 */
	public String getKpiName() {
		return kpiName;
	}

	/**
	 * @param aKpiName the kpiName
	 */
	public void setKpiName(String aKpiName) {
		kpiName = aKpiName;
	}
}
