package com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVFbcVfwBestellung2023EO}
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
 * @date 06.01.2022 10:57
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_FBC_VFW_BESTELLUNG_2023_ENTITY.ENTITY_NAME)
public class BCcVFbcVfwBestellung2023EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 8704961392616835454L;
}

