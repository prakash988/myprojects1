/**
 * CustomerSelectionBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerSelectionBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSelectionItemOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel',
		'PSAFS.view.selection.CreateCustomerSelectionDialog',
		'PSAFS.view.selection.CustomerSelectionBrowseTabController',
		'PSAFS.view.selection.CustomerSelectionBrowseTabViewModel',
		'PSAFS.view.selection.CustomerSelectionDetailTab'
	],

	viewModel: { type: 'psafsCustomerSelectionBrowseTabViewModel' },
	controller: 'psafsCustomerSelectionBrowseTabController',

	getSelectionDetailTabConfig: function () {
		return { xtype: 'psafsCustomerSelectionDetailTab' };
	},

	lazyItems: [{
		xtype: 'psafsCreateCustomerSelectionDialog',
		lazyConfigName: 'createCustomerSelectionDialog'
	}],

	title: PSAFS.i18n.text.customer.selection.SELECTIONMANAGEMENT,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			handler: 'onBtnNew',
			highlight: true,
			behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
			bind: {
				behavior: '{createBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			highlight: true,
			disabled: true,
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel.metadata.customerSelectionListExportPermissionLevel.name
			},
			columns: function () {
				var fCustomerSelectionItemOTO = PSAFS.modelGen.customer.CustomerSelectionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.customer.selection.field.label.SELECTIONNAME,
						metadata: fCustomerSelectionItemOTO.customerSelectionName,
						tooltip: PSAFS.i18n.text.customer.selection.field.label.SELECTIONNAME,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CREATEAT,
						metadata: fCustomerSelectionItemOTO.createdAt,
						tooltip: PSAFS.i18n.text.common.field.label.CREATEAT,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
						metadata: fCustomerSelectionItemOTO.createByUserName,
						tooltip: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.selection.field.label.LASTCHANGEDAT,
						metadata: fCustomerSelectionItemOTO.changedAt,
						tooltip: PSAFS.i18n.text.customer.selection.field.label.LASTCHANGEDAT,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.selection.LASTCHANGEDBYUSERNAME,
						metadata: fCustomerSelectionItemOTO.changedByUserName,
						tooltip: PSAFS.i18n.text.customer.selection.LASTCHANGEDBYUSERNAME,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.selection.CUSTOMERCOUNT,
						metadata: fCustomerSelectionItemOTO.customerCount,
						tooltip: PSAFS.i18n.text.customer.selection.CUSTOMERCOUNT,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.selection.CUSTOMERPERSONCOUNT,
						metadata: fCustomerSelectionItemOTO.customerPersonCount,
						tooltip: PSAFS.i18n.text.customer.selection.CUSTOMERPERSONCOUNT,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.selection.field.label.LASTEXPORTEDAT,
						metadata: fCustomerSelectionItemOTO.exportedAt,
						tooltip: PSAFS.i18n.text.customer.selection.field.label.LASTEXPORTEDAT,
						cellTooltip: true
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});
