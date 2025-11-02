package com.bcpraha.prj.hdsm.dal.eo.planer;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerBestellungEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 18.03.2022 11:25
 */

@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_VFW_BESTELLUNG_2020_ENTITY.ENTITY_NAME)
public class BCcPlanerBestellungEO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 1953339427053673816L;
}

