package com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVVfwBestellung2023EO}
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
 * @date 21.12.2022 14:50
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_VFW_BESTELLUNG_2023_ENTITY.ENTITY_NAME)
public class BCcVVfwBestellung2023EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = 7692747711463572076L;
}
