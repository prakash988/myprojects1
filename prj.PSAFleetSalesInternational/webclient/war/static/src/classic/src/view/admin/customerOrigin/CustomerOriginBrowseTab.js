/**
 * Customer Origin Browse Tab
 *
 * @author bretislav.kindl
 * @since 21.06.2021
 */
Ext.define('PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerOrigin',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel',
		'PSAFS.modelGen.admin.customerorigin.CustomerOriginItemOTOModel',
		'PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTabController',
		'PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTabModel',
		'PSAFS.view.admin.customerOrigin.CustomerOriginDetailDialog'
	],


	viewModel: {
		type: 'psafsCustomerOriginModel'
	},

	controller: 'psafsCustomerOriginController',

	lazyItems: [{
		xtype: 'psafsCustomerOriginDetailDialog',
		lazyConfigName: 'customerOriginDialog'
	}],

	title: PSAFS.i18n.text.admin.customerOrigin.browseTab.title.CUSTOMERORIGIN,

	listeners: {
		activate: 'onActivateRefresh',
		datachanged: 'onRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{creationBehavior}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			fit: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel.metadata.customerOriginListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.customerorigin.CustomerOriginItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.MARKETNAME,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.MARKETNAME,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							store: {
								type: 'bcKeyValueStore',
								url: 'customerOrigin/readAvailableFilterMarketNameList.json'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.ACTIVE,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.ACTIVE,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.CUSTOMERCARETYPE,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.CUSTOMERCARETYPE,
						metadata: metaData.customerCareType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.CUSTOMERORIGINCODE,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.CUSTOMERORIGINCODE,
						metadata: metaData.customerOriginCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.EXTERNALCUSTOMERORIGINCODE,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.EXTERNALCUSTOMERORIGINCODE,
						metadata: metaData.externalCustomerOriginCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.label.CUSTOMERORIGINNAME,
						tooltip: PSAFS.i18n.text.admin.customerOrigin.browseTab.grid.column.tooltip.CUSTOMERORIGINNAME,
						metadata: metaData.customerOriginName,
						cellTooltip: true
					})
				]
			}
		}
	]
});