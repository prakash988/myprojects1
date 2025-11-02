/**
 * DealerDocument SubTab
 *
 * @author Sreeraj Rajappan
 * @since 11-12-2017
 */
Ext.define('PSAFS.view.dealer.document.DealerDocumentSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsDealerDocumentSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Separator',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel',
		'PSAFS.modelGen.resource.DataDocumentItemOTOModel',
		'PSAFS.view.dealer.document.DealerDocumentSubTabController',
		'PSAFS.view.dealer.document.DealerDocumentSubTabViewModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'PSAFS.view.dealer.document.DealerDocumentDetailDialog'
	],

	viewModel: {
		type: 'psafsDealerDocumentSubTabViewModel'
	},

	controller: 'psafsDealerDocumentSubTabController',

	title: PSAFS.i18n.text.document.dealer.title.DEALERDOCUMENT,

	lazyItems: [{
		xtype: 'psafsDealerDocumentDetailDialog',
		lazyConfigName: 'documentDialog'
	}],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{dealerDocumentBrowseStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{documentCreationBehavior}'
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
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel.metadata.dataDocumentListExportPermissionLevel.name
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					fDealerDocumentItemOTO = PSAFS.modelGen.resource.DataDocumentItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.document.field.label.KEYWORD,
						metadata: fDealerDocumentItemOTO.keyword
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DESCRIPTION,
						metadata: fDealerDocumentItemOTO.description
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DOCUMENT,
						metadata: fDealerDocumentItemOTO.documentName,
						enableTooltip: false,
						renderer: 'documentColumnRenderer'
					})
				];
			}
		}
	]
});