/**
 * CustomerContactPersonBrowseSubTab
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.person.CustomerContactPersonBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerContactPersonBrowseSubTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerPersonItemOTOModel',
		'PSAFS.view.customer.person.CustomerContactPersonBrowseSubTabController',
		'PSAFS.view.customer.person.CustomerContactPersonBrowseSubTabViewModel'
	],

	uses: [
		'PSAFS.view.common.partner.CustomerPersonDetailDialog'
	],

	controller: 'psafsCustomerContactPersonBrowseSubTabController',
	viewModel: {
		type: 'psafsCustomerContactPersonBrowseSubTabViewModel'
	},

	lazyItems: [{
		xtype: 'psafsCustomerPersonDetailDialog',
		lazyConfigName: 'customerContactPersonDialog'
	}],

	layout: 'fit',

	listeners: {
		render: 'onRender',
		activate: 'onActivateRefresh'
	},

	title: PSAFS.i18n.text.common.title.CONTACTPERSON,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonEdit({
						handler: 'onEdit',
						modeBehavior: undefined,
						hidden: true,
						bind: {
							behavior: '{editBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonNew({
						handler: 'onCreateContactPerson',
						text: PSAFS.i18n.text.customer.btn.CREATECUSTOMERPERSON,
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonCreationPermissionLevel.name + '}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						hidden: true,
						bind: {
							behavior: '{viewBtnBehavior}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{contactPartnerListGridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonListExportPermissionLevel.name
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.customer.CustomerPersonItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						tooltip: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						metadata: metaData.isActive,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.person.grid.field.label.SECREATARY,
						tooltip: PSAFS.i18n.text.customer.person.grid.field.tooltip.SECREATARY,
						metadata: metaData.secretaryName,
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
						text: PSAFS.i18n.text.common.field.label.CITY,
						tooltip: PSAFS.i18n.text.common.field.label.CITY,
						metadata: metaData.city,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.ZIP,
						tooltip: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: metaData.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.MAIN,
						tooltip: PSAFS.i18n.text.customer.field.label.MAIN,
						metadata: metaData.isMain,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DRIVER,
						tooltip: PSAFS.i18n.text.customer.field.label.DRIVER,
						metadata: metaData.isDriver,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.BUSINESSPHONE,
						tooltip: PSAFS.i18n.text.common.field.label.BUSINESSPHONE,
						metadata: metaData.businessPhone,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.PRIVATEPHONE,
						tooltip: PSAFS.i18n.text.common.field.label.PRIVATEPHONE,
						metadata: metaData.privatePhone,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.MOBILE,
						tooltip: PSAFS.i18n.text.common.field.label.MOBILE,
						metadata: metaData.mobile,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.EMAIL,
						tooltip: PSAFS.i18n.text.common.field.label.EMAIL,
						metadata: metaData.email,
						cellTooltip: true
					})
				];
			}
		}
	]
});
