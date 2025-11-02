package com.bcpraha.prj.sdbp.dal.eo.system;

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
 * Title: {@link BCcDealerEO}
 * </p>
 * <p>
 * Description: The dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 13. 10. 2014 15:30:31
 */
@Entity
@Table(name = BCcgMetadata.DSY_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_NULLABLE, unique = true)
	private BCcDataId dealerId;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	@Nullable(BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE, length = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	private String dealerName;

	/**
	 * Constructs {@link BCcDealerEO}
	 */
	public BCcDealerEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerId();
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber to set
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @param aDealerName the dealerName to set
	 */
	public void setDealerName(String aDealerName) {
		dealerName = aDealerName;
	}

}
