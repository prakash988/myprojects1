package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
 * Title: {@link BCcUserNumberSequenceEO}
 * </p>
 * <p>
 * Description: User number sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 22.9.2020 22:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcUserNumberSequenceEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.USER_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.USER_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.USER_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId userNumberSequenceId;

	@Nullable(BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.NEXT_USER_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.NEXT_USER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_NUMBER_SEQUENCE_ENTITY.NEXT_USER_NUMBER_NULLABLE)
	private Integer nextUserNumber;

	/**
	 * Constructs {@link BCcUserNumberSequenceEO}
	 */
	public BCcUserNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserNumberSequenceId();
	}

	/**
	 * @return the userNumberSequenceId
	 */
	public BCcDataId getUserNumberSequenceId() {
		return userNumberSequenceId;
	}
	
	/**
	 * @return the nextUserNumber
	 */
	public Integer getNextUserNumber() {
		return nextUserNumber;
	}

	/**
	 * @param aNextUserNumber the nextUserNumber to set
	 */
	public void setNextUserNumber(Integer aNextUserNumber) {
		nextUserNumber = aNextUserNumber;
	}

}
