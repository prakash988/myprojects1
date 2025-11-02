package com.bcpraha.prj.sdbp.dal.eo.car;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarNadinActionEO}
 * </p>
 * <p>
 * Description: Car nadin action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 15:13
 */
@Entity
@Table(name = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarNadinActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_NADIN_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_NADIN_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_NADIN_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId carNadinActionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_LENGTH)
	private String nadinActionCode;

	/**
	 * {@link BCcCarNadinActionEO}
	 */
	public BCcCarNadinActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarNadinActionId();
	}

	/**
	 * Gets car nadin action id.
	 *
	 * @return the car nadin action id
	 */
	public BCcDataId getCarNadinActionId() {
		return carNadinActionId;
	}

	/**
	 * Gets car.
	 *
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * Sets car.
	 *
	 * @param aCar the car
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * Gets nadin action code.
	 *
	 * @return the nadin action code
	 */
	public String getNadinActionCode() {
		return nadinActionCode;
	}

	/**
	 * Sets nadin action code.
	 *
	 * @param aNadinActionCode the nadin action code
	 */
	public void setNadinActionCode(String aNadinActionCode) {
		nadinActionCode = aNadinActionCode;
	}
}
