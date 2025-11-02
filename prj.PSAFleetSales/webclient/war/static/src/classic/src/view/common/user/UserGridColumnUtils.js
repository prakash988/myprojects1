/**
 * UserGridColumnUtils
 * Singleton
 * @author Sreeraj Rajappan
 * @since 20-12-2017
 */
Ext.define('PSAFS.view.common.user.UserGridColumnUtils', {

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerUserItemOTOModel'
	],

	singleton: true,

	getAllUserGridColumns: function () {
		var metaData = PSAFS.modelGen.customer.CustomerUserItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.GENERATEDAT,
				tooltip: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.GENERATEDAT,
				metadata: metaData.createdAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.GENERATEDBY,
				tooltip: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.GENERATEDBY,
				metadata: metaData.createByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.contact.field.label.CONTACT_TARGET_NUMBER,
				tooltip: PSAFS.i18n.keys.contact.field.label.CONTACT_TARGET_NUMBER,
				metadata: metaData.businessCustomerNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.NAME,
				tooltip: PSAFS.i18n.text.common.field.label.NAME,
				metadata: metaData.customerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.JOB,
				tooltip: PSAFS.i18n.text.common.field.label.JOB,
				metadata: metaData.jobName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.SALUTATION,
				tooltip: PSAFS.i18n.text.common.field.label.SALUTATION,
				metadata: metaData.salutation,
				filter: {
					xtype: 'bcKeyValueCombo',
					addEmptyValue: true,
					store: {
						type: 'bcKeyValueStore',
						url: 'system/readSalutationList.json'
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				tooltip: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata: metaData.firstName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.LASTNAME,
				tooltip: PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata: metaData.lastName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.STREET,
				tooltip: PSAFS.i18n.text.common.field.label.STREET,
				metadata: metaData.street,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.STREETNUMBER,
				tooltip: PSAFS.i18n.text.common.field.label.STREETNUMBER,
				metadata: metaData.streetNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.ZIP,
				tooltip: PSAFS.i18n.text.common.field.label.ZIP,
				metadata: metaData.zip,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.CITY,
				tooltip: PSAFS.i18n.text.common.field.label.CITY,
				metadata: metaData.city,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.PHONE,
				tooltip: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: metaData.businessPhone,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.EMAIL,
				tooltip: PSAFS.i18n.text.common.field.label.EMAIL,
				metadata: metaData.email,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.menu.label.ROLE,
				tooltip: PSAFS.i18n.text.common.menu.label.ROLE,
				metadata: metaData.userRole,
				filter: {
					xtype: 'bcKeyValueCombo',
					addEmptyValue: true,
					store: {
						type: 'bcKeyValueStore',
						url: 'customer/readAvailableCustomerUserRoles.json',
						proxy: {
							extraParams: {
								enumName: PSAFS.EnumMetadata.system.UserRole.systemName
							}
						}
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
				tooltip: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
				metadata: metaData.active,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					triggerAction: 'all',
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			})
		]
	}
});