package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerTrafficLightEO}
 * </p>
 * <p>
 * Description: customer traffic light
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 5:58 PM
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerTrafficLightEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE, unique = true)
	private BCcDataId customerTrafficLightId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH)
	private String customerTrafficLightCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.CUSTOMER_TRAFFIC_LIGHT_NAME_LENGTH)
	private String customerTrafficLightName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.IS_INTERNATIONAL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.IS_INTERNATIONAL_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.IS_INTERNATIONAL_NULLABLE)
	private boolean isInternational;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.COLOR_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.COLOR_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.COLOR_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.COLOR_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.COLOR_LENGTH)
	private String color;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY.EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH)
	private String externalCustomerTrafficLightCode;

	/**
	 * Constructs {@link BCcCustomerTrafficLightEO}
	 */
	public BCcCustomerTrafficLightEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerTrafficLightId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerTrafficLightId();
	}

	@Override
	public String getItemCode() {
		return getCustomerTrafficLightCode();
	}

	@Override
	public String getItemName() {
		return getCustomerTrafficLightName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCustomerTrafficLightCode();
	}

	/**
	 * @return the customerTrafficLightId
	 */
	public BCcDataId getCustomerTrafficLightId() {
		return customerTrafficLightId;
	}

	/**
	 * @return the customerTrafficLightCode
	 */
	public String getCustomerTrafficLightCode() {
		return customerTrafficLightCode;
	}

	/**
	 * @return the customerTrafficLightName
	 */
	public String getCustomerTrafficLightName() {
		return customerTrafficLightName;
	}

	/**
	 * @return the isInternational
	 */
	public boolean isInternational() {
		return isInternational;
	}

	/**
	 * @return the color
	 */
	public String getColor() {
		return color;
	}

	/**
	 * @return the externalCustomerTrafficLightCode
	 */
	public String getExternalCustomerTrafficLightCode() {
		return externalCustomerTrafficLightCode;
	}

}
