package com.bcpraha.prj.psafs.dal.dao.common;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.math.BigDecimal;
import java.util.Map;

import javax.persistence.metamodel.Attribute;
import javax.persistence.metamodel.EntityType;

import org.hibernate.Metamodel;
import org.hibernate.SessionFactory;
import org.hibernate.usertype.UserType;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanCreationException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.lang.NonNull;
import org.springframework.orm.hibernate5.HibernateTransactionManager;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.common.datamng.annotation.Numeric;

/**
 * <p>
 * Title: {@link BCcEntityObjectFieldValidator }
 * </p>
 * <p>
 * Description: Entity field validator. Validator expects a map of types, that are going to be validated.
 * Validator scans entities and its fields . Every field that has similar type as any key in map should have
 * an annotation org.hibernate.annotations.Type defined with the type corresponding to the map key value. If not, the exception is thrown.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.8.2013 8:39:30
 */
public class BCcEntityObjectFieldValidator implements BeanPostProcessor {

	private Map<Class<?>, Class<? extends UserType>> typeMap;

	private boolean enforceNumberPrecisionDefinition;

	/**
	 * Sets the type map
	 *
	 * @param aTypeMap the type map
	 */
	public void setTypeMap(Map<Class<?>, Class<? extends UserType>> aTypeMap) {
		typeMap = aTypeMap;
	}

	/**
	 * Sets the value of the enforce number precision definition boolean flag
	 *
	 * @param aEnforceNumberPrecisionDefinition enforce number precision definition value
	 */
	public void setEnforceNumberPrecisionDefinition(boolean aEnforceNumberPrecisionDefinition) {
		enforceNumberPrecisionDefinition = aEnforceNumberPrecisionDefinition;
	}

	@Override
	public Object postProcessBeforeInitialization(@NonNull Object aBean, String aBeanName) throws BeansException {
		return aBean;
	}

	@Override
	public Object postProcessAfterInitialization(@NonNull Object aBean, String aBeanName) throws BeansException {
		if (aBean instanceof HibernateTransactionManager) {
			HibernateTransactionManager transactionManager = (HibernateTransactionManager) aBean;
			SessionFactory sessionFactory = transactionManager.getSessionFactory();
			if (sessionFactory != null) {
				if (typeMap == null) {
					throw new IllegalArgumentException("Map for the field validation was not provided.");
				}
				Metamodel metamodel = sessionFactory.getMetamodel();
				checkEntityObjects(metamodel);
			}
		}

		return aBean;
	}

	private void checkEntityObjects(Metamodel aMetamodel) {
		for (EntityType<?> entityType : aMetamodel.getEntities()) {
			for (Attribute<?, ?> attribute : entityType.getAttributes()) {
				Class<?> javaType = attribute.getJavaType();
				if (typeMap.containsKey(javaType)) {
					validateTypeAnnotation(attribute, entityType.getName(), typeMap.get(javaType));
				}
				if (enforceNumberPrecisionDefinition) {
					validateNumericAnnotation(attribute, entityType.getName());
				}
				validateAttribute(entityType, attribute);
			}
		}
	}

	/**
	 * Additional attribute validations. Can be extended
	 *
	 * @param aEntityType entity type
	 * @param aAttribute attribute
	 */
	protected void validateAttribute(EntityType<?> aEntityType, Attribute<?, ?> aAttribute) {
	}

	private void validateTypeAnnotation(Attribute<?, ?> aAttribute, String aEntityName, Class<?> aClass) {

		Member member = aAttribute.getJavaMember();
		if (member instanceof Field) {
			for (Annotation annotation : ((Field) member).getAnnotations()) {
				if (BCsObjectUtils.objectsEqual(annotation.annotationType(), org.hibernate.annotations.Type.class)) {
					org.hibernate.annotations.Type typeAnnotation = (org.hibernate.annotations.Type) annotation;
					String type = typeAnnotation.type();
					Class<?> customTypeClass;
					try {
						customTypeClass = Class.forName(type);
					}
					catch (ClassNotFoundException ex) {
						throw new BeanCreationException(aEntityName + "." + aAttribute.getName() + ": invalid custom type [" + type + "]", ex);
					}
					if (aClass.isAssignableFrom(customTypeClass)) {
						return;
					}
				}
			}
			throw new BeanCreationException(aEntityName + "." + aAttribute.getName()
					+ ": annotation @Type(value = ? extends " + aClass.getSimpleName() + ") is missing!");
		}
	}

	private void validateNumericAnnotation(Attribute<?, ?> aAttribute, String aEntityName) {

		Member member = aAttribute.getJavaMember();
		if (member instanceof Field) {

			Numeric numericAnnotation = ((Field) member).getAnnotation(Numeric.class);
			if (((Field) member).getType().equals(BigDecimal.class)) {

				javax.persistence.Column columnAnnotation = ((Field) member).getAnnotation(javax.persistence.Column.class);
				if (columnAnnotation != null
						&& (columnAnnotation.insertable() || columnAnnotation.updatable())
						&& numericAnnotation == null) {

					throw new BeanCreationException(aEntityName + "." + aAttribute.getName() + ": annotation @Numeric is missing!");
				}
			}
			else if (numericAnnotation != null) {

				throw new BeanCreationException(
						aEntityName + "." + aAttribute.getName() + ": annotation @Numeric can be applied only to BigDecimal fields!");
			}
		}
	}

}