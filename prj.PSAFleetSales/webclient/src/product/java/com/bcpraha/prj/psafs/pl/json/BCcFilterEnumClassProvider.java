package com.bcpraha.prj.psafs.pl.json;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.web.json.BCiFilterEnumClassProvider;
import com.bcpraha.prj.psafs.bl.facade.system.BCiEnumFacade;

/**
 * <p>
 * Title: {@link BCcFilterEnumClassProvider}
 * </p>
 * <p>
 * Description: Implements {@link BCiFilterEnumClassProvider}.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 14.2.2011 17:21:08
 * @version $Rev:$
 */
@Service
public class BCcFilterEnumClassProvider implements BCiFilterEnumClassProvider {

	@Autowired
	private BCiEnumFacade enumFacade;
	
	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return enumFacade.getEnumClasses();
	}

}
