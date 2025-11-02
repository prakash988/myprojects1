/**
 * ContactGridColumnUtils
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.common.contact.ContactGridColumnUtils', {

	requires: [
		'BC.ToMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.IconClassMap',
		'PSAFS.IconClassMapCustom',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactItemOTOModel'
	],

	singleton: true,

	getAllColumns: function () {
		var metaData = PSAFS.modelGen.contact.ContactItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.common.field.label.STATE,
				metadata: metaData.trafficLight,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true,
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.contact.ContactTrafficLight.systemName,
					matchFieldWidth: false,
					listeners: {
						afterrender: function(c){
							c.store.on('load', function () {
								c.getStore().each(function (record) {

									if (Ext.isDefined(record.getId())) {
										record.set(BC.ToMetadata.LocalizedEnumOTO.fields.text.name, record.getData().text.split(" ")[0]);
									}
								});
							});
						}
					},
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				}
			}),
			getCol({
				text: PSAFS.i18n.text.contact.grid.field.label.CONTACTDATE,
				tooltip: PSAFS.i18n.text.contact.grid.field.label.CONTACTDATE,
				metadata: metaData.contactStartDate,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.field.label.RESPONSIBLEUSERNAME,
				tooltip: PSAFS.i18n.text.contact.field.label.RESPONSIBLEUSERNAME,
				metadata: metaData.responsibleUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.field.label.CONTACTTARGETTYPE,
				tooltip: PSAFS.i18n.text.contact.field.label.CONTACTTARGETTYPE,
				metadata: metaData.contactTargetType,
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.contact.ContactTargetType.systemName
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.keys.contact.field.label.CONTACT_TARGET_NUMBER,
				metadata: metaData.contactTargetNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.NAME,
				tooltip: PSAFS.i18n.text.common.field.label.NAME,
				metadata: metaData.contactTargetName,
				cellTooltip: true,
				renderer: 'nameLinkRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.ZIP,
				tooltip: PSAFS.i18n.text.common.field.label.ZIP,
				metadata: metaData.contactTargetZip,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.field.label.CITY,
				tooltip: PSAFS.i18n.text.common.field.label.CITY,
				metadata: metaData.contactTargetCity,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
				tooltip: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
				metadata: metaData.customerClassificationName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.field.label.CONTACTTYPE,
				tooltip: PSAFS.i18n.text.contact.field.label.CONTACTTYPE,
				metadata: metaData.contactType,
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.contact.ContactType.systemName
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.field.label.CONTACTCATEGORY,
				tooltip: PSAFS.i18n.text.contact.field.label.CONTACTCATEGORY,
				metadata: metaData.contactCategoryName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.field.label.CONFIDENTIAL,
				tooltip: PSAFS.i18n.text.contact.field.label.CONFIDENTIAL,
				metadata: metaData.isConfidential,
				filter: {
					xtype: 'bcBooleanCombo',
					reference: 'grid-icon-boolean-combo-filter',
					iconMapper: PSAFS.IconClassMapCustom,
					triggerAction: 'all',
					forceSelection: true,
					addEmptyValue: true
				},
				renderer: 'lockUnlockRenderer',
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.grid.field.label.CONTACTCREATEBYUSERNAME,
				tooltip: PSAFS.i18n.text.contact.grid.field.label.CONTACTCREATEBYUSERNAME,
				metadata: metaData.contactCreatedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.contact.grid.field.label.CONTACTCREATEAT,
				tooltip: PSAFS.i18n.text.contact.grid.field.label.CONTACTCREATEAT,
				metadata: metaData.contactCreatedAt,
				cellTooltip: true
			})
		]
	}
});