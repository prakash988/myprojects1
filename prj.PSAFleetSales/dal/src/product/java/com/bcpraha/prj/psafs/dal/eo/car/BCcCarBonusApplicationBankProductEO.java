package com.bcpraha.prj.psafs.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationBankProductEO}
 * </p>
 * <p>
 * Description: Car bonus application - bank product
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/10/2019 1:04 PM
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationBankProductEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationBankProductId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE)
	private BCcCarBonusApplicationEO carBonusApplication;

	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY.EXTERNAL_BANK_PRODUCT_ID_NULLABLE)
	private BCcExternalBankProductEO externalBankProduct;

	/**
	 * Constructs {@link BCcCarBonusApplicationBankProductEO}
	 */
	public BCcCarBonusApplicationBankProductEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationBankProductId();
	}

	/**
	 * @return the carBonusApplicationBankProductId
	 */
	public BCcDataId getCarBonusApplicationBankProductId() {
		return carBonusApplicationBankProductId;
	}

	/**
	 * @return the carBonusApplication
	 */
	public BCcCarBonusApplicationEO getCarBonusApplication() {
		return carBonusApplication;
	}

	/**
	 * @param aCarBonusApplication the carBonusApplication
	 */
	public void setCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplication) {
		carBonusApplication = aCarBonusApplication;
	}

	/**
	 * @return externalBankProduct
	 */
	public BCcExternalBankProductEO getExternalBankProduct() {
		return externalBankProduct;
	}

	/**
	 * @param aExternalBankProduct the externalBankProduct
	 */
	public void setExternalBankProduct(BCcExternalBankProductEO aExternalBankProduct) {
		externalBankProduct = aExternalBankProduct;
	}
}
