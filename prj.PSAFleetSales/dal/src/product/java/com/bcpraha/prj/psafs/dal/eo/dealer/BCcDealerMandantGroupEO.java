package com.bcpraha.prj.psafs.dal.eo.dealer;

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
 * Title: {@link BCcDealerMandantGroupEO}
 * </p>
 * <p>
 * Description: Dealer mandant group EO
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
@Table(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerMandantGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DEALER_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DEALER_MANDANT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DEALER_MANDANT_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId dealerMandantGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.PEUGEOT_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.PEUGEOT_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.PEUGEOT_DEALER_ID_NULLABLE)
	private BCcDealerEO peugeotDealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.CITROEN_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.CITROEN_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.CITROEN_DEALER_ID_NULLABLE)
	private BCcDealerEO citroenDealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DS_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DS_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_MANDANT_GROUP_ENTITY.DS_DEALER_ID_NULLABLE)
	private BCcDealerEO dsDealer;

	/**
	 * Constructs {@link BCcDealerMandantGroupEO}
	 */
	public BCcDealerMandantGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerMandantGroupId();
	}

	/**
	 * @return the dealerMandantGroupId
	 */
	public BCcDataId getDealerMandantGroupId() {
		return dealerMandantGroupId;
	}

	/**
	 * @return the peugeotDealer
	 */
	public BCcDealerEO getPeugeotDealer() {
		return peugeotDealer;
	}

	/**
	 * @param aPeugeotDealer the peugeotDealer to set
	 */
	public void setPeugeotDealer(BCcDealerEO aPeugeotDealer) {
		peugeotDealer = aPeugeotDealer;
	}

	/**
	 * @return the citroenDealer
	 */
	public BCcDealerEO getCitroenDealer() {
		return citroenDealer;
	}

	/**
	 * @param aCitroenDealer the citroenDealer to set
	 */
	public void setCitroenDealer(BCcDealerEO aCitroenDealer) {
		citroenDealer = aCitroenDealer;
	}

	/**
	 * @return the dsDealer
	 */
	public BCcDealerEO getDsDealer() {
		return dsDealer;
	}

	/**
	 * @param aDsDealer the dsDealer to set
	 */
	public void setDsDealer(BCcDealerEO aDsDealer) {
		dsDealer = aDsDealer;
	}

}
