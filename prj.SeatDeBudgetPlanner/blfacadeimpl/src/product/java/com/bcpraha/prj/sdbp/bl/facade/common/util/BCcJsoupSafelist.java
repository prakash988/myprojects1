package com.bcpraha.prj.sdbp.bl.facade.common.util;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Element;
import org.jsoup.safety.Safelist;

/**
 * <p>
 * Title: {@link BCcJsoupSafelist}
 * </p>
 * <p>
 * Description: Jsoup Safelist
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.11.2022 13:09
 */
public class BCcJsoupSafelist extends Safelist {

	private final Map<BCcTagName, Map<BCcAttributeKey, Set<BCcAttributeValue>>> allowedAttributeValues;

	/**
	 * Constructs {@link BCcJsoupSafelist}
	 */
	public BCcJsoupSafelist() {
		super();
		allowedAttributeValues = new HashMap<>();
	}

	/**
	 * Constructs {@link BCcJsoupSafelist}
	 *
	 * @param aCopy the copy
	 */
	public BCcJsoupSafelist(Safelist aCopy) {
		super(aCopy);
		allowedAttributeValues = new HashMap<>();
	}

	/**
	 * @return safelist
	 * @see Safelist#none()
	 */
	public static BCcJsoupSafelist none() {
		return new BCcJsoupSafelist();
	}

	/**
	 * @return simple text safelist
	 * @see Safelist#simpleText()
	 */
	public static BCcJsoupSafelist simpleText() {
		return new BCcJsoupSafelist(Safelist.simpleText());
	}

	/**
	 * @return basic safelist
	 * @see Safelist#basic()
	 */
	public static BCcJsoupSafelist basic() {
		return new BCcJsoupSafelist(Safelist.basic());
	}

	/**
	 * @return basic safelist with images
	 * @see Safelist#basicWithImages()
	 */
	public static BCcJsoupSafelist basicWithImages() {
		return new BCcJsoupSafelist(Safelist.basicWithImages());
	}

	/**
	 * @return relaxed safelist
	 * @see Safelist#relaxed() ()
	 */
	public static BCcJsoupSafelist relaxed() {
		return new BCcJsoupSafelist(Safelist.relaxed());
	}

	@Override
	public BCcJsoupSafelist addTags(String... aTags) {
		super.addTags(aTags);
		return this;
	}

	@Override
	public BCcJsoupSafelist removeTags(String... aTags) {
		super.removeTags(aTags);
		return this;
	}

	@Override
	public BCcJsoupSafelist addAttributes(String aTag, String... aAttributes) {
		super.addAttributes(aTag, aAttributes);
		return this;
	}

	@Override
	public BCcJsoupSafelist removeAttributes(String aTag, String... aAttributes) {
		super.removeAttributes(aTag, aAttributes);
		return this;
	}

	@Override
	public BCcJsoupSafelist addEnforcedAttribute(String aTag, String aAttribute, String aValue) {
		super.addEnforcedAttribute(aTag, aAttribute, aValue);
		addAllowedAttributeValue(aTag, aAttribute, aValue);
		return this;
	}

	@Override
	public BCcJsoupSafelist removeEnforcedAttribute(String aTag, String aAttribute) {
		super.removeEnforcedAttribute(aTag, aAttribute);
		return this;
	}

	@Override
	public BCcJsoupSafelist preserveRelativeLinks(boolean aPreserve) {
		super.preserveRelativeLinks(aPreserve);
		return this;
	}

	@Override
	public BCcJsoupSafelist addProtocols(String aTag, String aAttribute, String... aProtocols) {
		super.addProtocols(aTag, aAttribute, aProtocols);
		return this;
	}

	@Override
	public BCcJsoupSafelist removeProtocols(String aTag, String aAttribute, String... aRemoveProtocols) {
		super.removeProtocols(aTag, aAttribute, aRemoveProtocols);
		return this;
	}

	/**
	 * @param aTag tag
	 * @param aAttribute attribute
	 * @param aValue value
	 * @return this
	 */
	public BCcJsoupSafelist addAllowedAttributeValue(String aTag, String aAttribute, String aValue) {
		Validate.notEmpty(aTag);
		Validate.notEmpty(aAttribute);
		Validate.notEmpty(aValue);

		BCcTagName tagName = BCcTagName.valueOf(aTag);
		addTags(aTag);
		BCcAttributeKey attrKey = BCcAttributeKey.valueOf(aAttribute);
		BCcAttributeValue attrVal = BCcAttributeValue.valueOf(aValue.replaceAll(" ", ""));

		allowedAttributeValues.computeIfAbsent(tagName, v -> new HashMap<>()).computeIfAbsent(attrKey, v -> new HashSet<>()).add(attrVal);

		return this;
	}

	/**
	 * @param aTag tag
	 * @param aAttribute attribute
	 * @param aValue value
	 * @return this
	 */
	public BCcJsoupSafelist removeAllowedAttribute(String aTag, String aAttribute, String aValue) {
		Validate.notEmpty(aTag);
		Validate.notEmpty(aAttribute);

		BCcTagName tagName = BCcTagName.valueOf(aTag);
		if (allowedAttributeValues.containsKey(tagName)) {
			BCcAttributeKey attrKey = BCcAttributeKey.valueOf(aAttribute);
			Map<BCcAttributeKey, Set<BCcAttributeValue>> okMap = allowedAttributeValues.get(tagName);
			if (okMap.containsKey(attrKey)) {
				BCcAttributeValue attrVal = BCcAttributeValue.valueOf(aValue.replaceAll(" ", ""));
				Set<BCcAttributeValue> okValueSet = okMap.get(attrKey);
				okValueSet.remove(attrVal);

				if (okValueSet.isEmpty()) {
					okMap.remove(attrKey);
				}

				if (okMap.isEmpty()) {
					allowedAttributeValues.remove(tagName);
				}
			}

		}
		return this;
	}

	/**
	 * @param aTagName tag name
	 * @param aEl element
	 * @param aAttr attribute
	 * @return indicator whether the attribute is safe
	 */
	@Override
	protected boolean isSafeAttribute(String aTagName, Element aEl, Attribute aAttr) {
		if (aAttr.getValue().isBlank()) {
			return false;
		}

		if (super.isSafeAttribute(aTagName, aEl, aAttr)) {
			return true;
		}

		BCcTagName tag = BCcTagName.valueOf(aTagName);
		BCcAttributeKey key = BCcAttributeKey.valueOf(aAttr.getKey());

		Map<BCcAttributeKey, Set<BCcAttributeValue>> okMap = allowedAttributeValues.get(tag);
		if (okMap == null) {
			return false;
		}

		Stream<BCcAttributeValue> attributeValueStream = getAttributeValueStream(aAttr.getValue());
		if (aTagName.equals(":all")) {
			return attributeValueStream.allMatch(v -> okMap.get(key).contains(v));
		}
		Map<BCcAttributeKey, Set<BCcAttributeValue>> allTagOkMap = allowedAttributeValues.get(BCcTagName.valueOf(":all"));
		return attributeValueStream.allMatch(v -> okMap.get(key).contains(v) || (allTagOkMap != null && allTagOkMap.get(key).contains(v)));
	}

	/**
	 * @param aAttrValue attribute string value
	 * @return filtered stream of the BCcAttributeValue
	 */
	private Stream<BCcAttributeValue> getAttributeValueStream(String aAttrValue) {
		return Arrays.stream(aAttrValue.split(";"))
				.filter(v -> !v.isBlank())
				.map(v -> BCcAttributeValue.valueOf(v.replaceAll(" ", "")));
	}

	static class BCcTagName extends BCcTypedValue {
		BCcTagName(String aValue) {
			super(aValue);
		}

		static BCcTagName valueOf(String aValue) {
			return new BCcTagName(aValue);
		}
	}

	static class BCcAttributeKey extends BCcTypedValue {
		BCcAttributeKey(String aValue) {
			super(aValue);
		}

		static BCcAttributeKey valueOf(String aValue) {
			return new BCcAttributeKey(aValue);
		}
	}

	static class BCcAttributeValue extends BCcTypedValue {
		BCcAttributeValue(String aValue) {
			super(aValue);
		}

		static BCcAttributeValue valueOf(String aValue) {
			return new BCcAttributeValue(aValue);
		}
	}

	abstract static class BCcTypedValue {
		private final String value;

		BCcTypedValue(String aValue) {
			Validate.notNull(aValue);
			this.value = aValue;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((value == null) ? 0 : value.hashCode());
			return result;
		}

		@Override
		public boolean equals(Object aObj) {
			if (this == aObj) {
				return true;
			}
			if (aObj == null) {
				return false;
			}
			if (getClass() != aObj.getClass()) {
				return false;
			}
			BCcTypedValue other = (BCcTypedValue) aObj;
			if (value == null) {
				return other.value == null;
			}
			else {
				return value.equals(other.value);
			}
		}

		@Override
		public String toString() {
			return value;
		}
	}
}
