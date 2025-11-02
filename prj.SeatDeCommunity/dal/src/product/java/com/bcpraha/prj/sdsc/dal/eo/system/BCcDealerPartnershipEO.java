package com.bcpraha.prj.sdsc.dal.eo.system;

import java.util.Collection;
import java.util.HashSet;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerPartnershipEO}
 * </p>
 * <p>
 * Description: Dealer partnership EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 11:04 AM
 */
@Entity
@Table(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerPartnershipEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.DEALER_PARTNERSHIP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.DEALER_PARTNERSHIP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.DEALER_PARTNERSHIP_ID_NULLABLE, unique = true)
	private BCcDataId dealerPartnershipId;

	@Nullable(BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.EXTERNAL_DEALER_PARTNERSHIP_ID_NULLABLE)
	@Column(name = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.EXTERNAL_DEALER_PARTNERSHIP_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_PARTNERSHIP_ENTITY.EXTERNAL_DEALER_PARTNERSHIP_ID_NULLABLE)
	private Long externalDealerPartnershipIdent;

	@ManyToMany(fetch = FetchType.LAZY, cascade = {
			CascadeType.PERSIST, CascadeType.MERGE
	}, mappedBy = BCcgEntityMetadata.DEALER_EO.DEALER_PARTNERSHIP_COLLECTION, targetEntity = BCcDealerEO.class)
	private final Collection<BCcDealerEO> dealerCollection = new HashSet<>();

	/**
	 * Construct {@link BCcDealerPartnershipEO}
	 */
	public BCcDealerPartnershipEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerPartnershipId();
	}

	/**
	 * @return the dealerPartnershipId
	 */
	public BCcDataId getDealerPartnershipId() {
		return dealerPartnershipId;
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
	 * @return the externalDealerPartnershipIdent
	 */
	public Long getExternalDealerPartnershipIdent() {
		return externalDealerPartnershipIdent;
	}

	/**
	 * @param aExternalDealerPartnershipIdent the externalDealerPartnershipIdent to set
	 */
	public void setExternalDealerPartnershipIdent(Long aExternalDealerPartnershipIdent) {
		externalDealerPartnershipIdent = aExternalDealerPartnershipIdent;
	}

	/**
	 * @return the dealerCollection
	 */
	public Collection<BCcDealerEO> getDealerCollection() {
		return dealerCollection;
	}
}
