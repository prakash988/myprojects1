/**
 * Customer Arcad Sub Tab
 *
 * @author bretislav.kindl
 * @since 27.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerRrdiNumberSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerRrdiNumberRelationBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerRrdiNumberRelationItemOTOModel',
		'PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTabController',
		'PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTabViewModel',
		'PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialog'
	],

	controller: /*  */ 'psafsCustomerRrdiNumberSubTabController',
	viewModel: { type: 'psafsCustomerRrdiNumberSubTabViewModel' },

	lazyItems: [
		{
			xtype: 'psafsCustomerRrdiNumberRelationDetailDialog',
			lazyConfigName: 'customerRrdiNumberRelationDetailDialog',
			listeners: {
				datachanged: 'onRefresh'
			}
		}
	],

	title: PSAFS.i18n.text.customer.field.title.CUSTOMER_ARCAD_SUB_TAB_TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.CREATE_ARCAD_RELATION,
						handler: 'onNewArcad',
						bind: {
							permissionLevel: '{customerRrdiNumberRelationCreationPermissionLevel}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						highlight: true,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			gridConfig: PSAFS.EnumMetadata.grid.CustomerRrdiNumberRelationGridViewType.constants.DEFAULT.name,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.CustomerRrdiNumberRelationBrowseViewOTOModel.metadata.customerRrdiNumberRelationListExportPermissionLevel.name
			},
			flex: 1,

			listeners: {
				itemdblclick: 'onBtnDetail'
			},

			columns: function () {
				const m = PSAFS.modelGen.customer.CustomerRrdiNumberRelationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.customer.field.label.ACTIVE1,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.ACTIVE,
						metadata: m.active,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.ACTORTYPECODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.ACTORTYPECODE,
						metadata: m.rrdiNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.MANDANT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.MANDANT,
						metadata: m.mandant,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'customer/readAvailableRrdiMandantList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true,
						renderer: 'onBrandColumnRender'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.COMMERCIALNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.COMMERCIALNAME,
						metadata: m.commercialName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.STREET,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.STREET,
						metadata: m.street,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.ZIP,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.ZIP,
						metadata: m.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CITY,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CITY2,
						metadata: m.city,
						cellTooltip: true
					}),
					//TODO "Country establishment is missing on BL

					// getCol({
					// 	text: PSAFS.i18n.text.customer.field.label.CITY2,
					// 	tooltip: PSAFS.i18n.text.customer.field.tooltip.CITY1,
					//	metadata: m.c,
					// 	cellTooltip: true
					// }),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CITY1,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CITY,
						metadata: m.actorTypeCode,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'protocol/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.FISCALCODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.FISCALCODE,
						metadata: m.fiscalCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.SHORTNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.SHORTNAME,
						metadata: m.shortName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.RRDICREATEDAT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.RRDICREATEDAT,
						metadata: m.rrdiCreatedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.RRDITERMINATEDAT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.RRDITERMINATEDAT,
						metadata: m.rrdiTerminatedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CREATEDAT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CREATEDAT,
						metadata: m.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CREATEDBYUSERNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CREATEDBYUSERNAME,
						metadata: m.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DEACTIVATEDAT1,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.DEACTIVATEDAT1,
						metadata: m.deactivatedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DEACTIVATEDAT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.DEACTIVATEDAT,
						metadata: m.deactivatedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DEACTIVATEDBYUSERNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.DEACTIVATEDBYUSERNAME,
						metadata: m.newCarsActivities,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.EMAIL,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.EMAIL,
						metadata: m.email,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.PHONE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.PHONE,
						metadata: m.phone,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.COMPANYNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.COMPANYNAME,
						metadata: m.companyName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.NEWCARSACTIVITIESVALIDSINCE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.NEWCARSACTIVITIESVALIDSINCE,
						metadata: m.newCarsActivitiesValidSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.NEWCARSACTIVITIESVALIDUNTIL,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.NEWCARSACTIVITIESVALIDUNTIL,
						metadata: m.newCarsActivitiesValidUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.NEWCARSACTIVITIESTERMINATEDAT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.NEWCARSACTIVITIESTERMINATEDAT,
						metadata: m.newCarsActivitiesTerminatedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.LOCATION,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.LOCATION,
						metadata: m.location,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.COUNTRYCODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.COUNTRYCODE,
						metadata: m.countryCode
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.COUNTRYNAME1,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.COUNTRYNAME1,
						metadata: m.countryName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.COUNTRYNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.COUNTRYNAME,
						metadata: m.province,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.LANGUAGECODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.LANGUAGECODE,
						metadata: m.languageCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CONTACTPERSONNAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CONTACTPERSONNAME,
						metadata: m.contactPersonName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.FAX,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.FAX,
						metadata: m.fax,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.SIRENCODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.SIRENCODE,
						metadata: m.sirenCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.TAXCODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.TAXCODE,
						metadata: m.taxCode,
						cellTooltip: true
					})
				]
			}
		}]

});
