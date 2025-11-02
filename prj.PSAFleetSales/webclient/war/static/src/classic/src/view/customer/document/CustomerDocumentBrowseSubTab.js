/**
 * customer document browse subTab
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.view.customer.document.CustomerDocumentBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerDocumentBrowseSubTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDocumentItemOTOModel',
		'PSAFS.view.customer.document.CustomerDocumentBrowseSubTabController',
		'PSAFS.view.customer.document.CustomerDocumentBrowseSubTabViewModel',
		'PSAFS.view.customer.document.CustomerDocumentDetailDialog'
	],

	controller: 'psafsCustomerDocumentBrowseSubTabController',
	viewModel: {
		type: 'psafsCustomerDocumentBrowseSubTabViewModel'
	},

	lazyItems: [{ xtype: 'psafsCustomerDocumentDetailDialog', lazyConfigName: 'customerDocumentDialog' }],

	title: PSAFS.i18n.text.document.customer.title.CUSTOMERDOCUMENT,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{customerDocumentBrowseStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						text: PSAFS.i18n.text.customer.document.btn.NEU,
						bind: {
							behavior: '{documentCreationBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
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
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					fDealerDocumentItemOTO = PSAFS.modelGen.customer.CustomerDocumentItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.document.field.label.KEYWORD,
						metadata: fDealerDocumentItemOTO.keyword,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DESCRIPTION,
						metadata: fDealerDocumentItemOTO.description,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DOCUMENT,
						metadata: fDealerDocumentItemOTO.documentName,
						enableTooltip: false,
						renderer: 'documentColumnRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.document.field.label.INTERNAL,
						metadata: fDealerDocumentItemOTO.isInternal,
						enableTooltip: false,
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
					})
				];
			}
		}
	]
});
