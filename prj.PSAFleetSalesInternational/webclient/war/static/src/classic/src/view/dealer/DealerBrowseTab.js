/**
 * Dealer BrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsDealerBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerBrowseViewOTOModel',
		'PSAFS.modelGen.dealer.DealerItemOTOModel',
		'PSAFS.view.dealer.DealerBrowseTabController',
		'PSAFS.view.dealer.DealerBrowseTabViewModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'PSAFS.view.dealer.DealerDetailTab'
	],

	viewModel: { type: 'psafsDealerBrowseTabViewModel' },
	controller: /*  */ 'psafsDealerBrowseTabController',

	getDealerDetailTabConfig: function () {
		return { xtype: 'psafsDealerDetailTab' };
	},

	title: PSAFS.i18n.text.dealer.field.label.DEALER,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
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
				gridConfig: '{gridConfigCode}'
			},
			// flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},

			exportConfig: {
				permissionFieldName: PSAFS.modelGen.dealer.DealerBrowseViewOTOModel.metadata.dealerListExportPermissionLevel.name
			},

			columns: function () {
				const metaData = PSAFS.modelGen.dealer.DealerItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						tooltip: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						metadata: metaData.isActive,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{marketNameStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: metaData.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'dealer/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						tooltip: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						metadata: metaData.dealerNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.WEBDACNUMBER,
						tooltip: PSAFS.i18n.text.dealer.grid.field.label.WEBDACNUMBER,
						metadata: metaData.webDacNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.WEBDACOIC,
						tooltip: PSAFS.i18n.text.dealer.grid.field.label.WEBDACOIC,
						metadata: metaData.webDacOic,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						tooltip: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						metadata: metaData.dealerName,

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
						text: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
						tooltip: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
						metadata: metaData.salesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{salesAreaStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.B2B_USER,
						tooltip: PSAFS.i18n.text.common.field.label.B2B_USER,
						metadata: metaData.responsibleZoneManagerUserName,

						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.dealer.DealerBrowseTab.column.isScoringToolSupported.LABEL,
						tooltip: PSAFS.i18n.text.view.dealer.DealerBrowseTab.column.isScoringToolSupported.TOOLTIP,
						metadata: metaData.isScoringToolSupported,
						iconMapper: PSAFS.IconClassMap,

						iconOnly: true
					}),

				]
			}  //columns end

		}  // browseGrid end
	]
});