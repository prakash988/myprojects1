/**
 * Promote Action Toc Browse Grid Dialog
 *
 * @author bretislav.kindl
 * @since 21.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpPromoteActionTocBrowseGridDialog',

	requires: [
		'BC.EnumMetadata',
		'BC.IconClassMap',
		'BC.component.Button',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.TransactionSelectionGridPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.Check',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel',
		'SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialogController',
		'SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialogModel'
	],


	viewModel: {
		type: 'sdbpPromoteActionTocBrowseGridDialogModel'
	},

	controller: 'sdbpPromoteActionTocBrowseGridDialogController',

	/**
	 * @event newTocItemList
	 */

	title: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.TITLE,

	listeners: {
		render: 'onRender'
	},

	autoWidth: true,

	buttons: [
		'->',
		BC.component.Button.createButtonSave({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.ADDSELECTEDBTN,
			handler: 'onSave',
			bind: {
				disabled: '{!transactionId}'
			}
		}),
		BC.component.Button.createButtonClose({
			handler: 'onClose'
		})
	],

	margin: 0,
	padding: 0,
	width: 1200,
	scrollable: true,
	modal: true,
	closable: false,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			reference: 'promoteActionTocBrowseGrid',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			filteringConfig: {
				id: 'carBrowseFilter',
				useEmptyValueFilter: true
			},
			exportConfig: {
				requestConfig: {
					method: 'POST'
				}
			},
			plugins: [
				{
					ptype: 'bcTransactionSelectionGridPlugin',
					id: 'promoteActionTocTransactionSelectionGridPlugin',
					checkColumnDataIndex: SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel.metadata.isSelected.name,
					permissionFieldName: 'dummyPermission',
					extraParamsName: 'transactionSelectionExtraParams',
					urlStartTransaction: 'textBlock/startPromoteActionTocTextBlockSelectionTransaction.json',
					urlCloseTransaction: 'textBlock/rollbackPromoteActionTocTextSelectionTransaction.json',
					urlSelect: 'textBlock/selectPromoteActionTocTextBlock.json',
					urlDeselect: 'textBlock/deselectPromoteActionTocTextBlock.json',
					urlSelectAll: 'none',
					urlDeselectAll: 'none',
					idPropertyName: 'tocTextBlockId',
					/**
					 * @override
					 */
					onResponseData: function (store, response) { //onResponseData function overwrite to remove selectAll and deselectAll buttons
						var bulkSelectionPermissionLevel = BC.utils.BehaviorUtils.behaviors.HIDDEN;
						if (response && response.data && response.data.hasOwnProperty(this.getPermissionFieldName())) {
							bulkSelectionPermissionLevel = response.data[this.getPermissionFieldName()];
						} else {
							throw this.getClassName() + ' the ' + this.getPermissionFieldName() + ' property hast\'t been found in  response data.';
						}
						this.getSelectionColumn().setPermissionLevel(bulkSelectionPermissionLevel);
					},
					/**
					 * @override
					 */
					onBeforeDestroy: function () {
						if (this.getCmp().hasOwnProperty('saveFlag') && this.getCmp().saveFlag) {
							return;
						}
						this.closeTransaction();
					}
				},
			],
			flex: 1,
			columns: function () {
				const metadata = SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						xtype: 'checkcolumn',
						metadata: metadata.isSelected,
						sortable: false,
						hidden: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.active.TOOLTIP,
						metadata: metadata.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.TOCCATEGORYNAME,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.tocCategoryName.TOOLTIP,
						metadata: metadata.tocCategoryName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{availableTocCategoryStore}'
							},
						}
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.TOCTEXTBLOCKCODE,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.tocTextBlockCode.TOOLTIP,
						metadata: metadata.tocTextBlockCode
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.PLAINTEXT,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.plainText.TOOLTIP,
						metadata: metadata.plainText
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.FORINTERNAL,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.forInternal.TOOLTIP,
						metadata: metadata.forInternal,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.FORDEALER,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.forDealer.TOOLTIP,
						metadata: metadata.forDealer,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.FORCUSTOMER,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.forCustomer.TOOLTIP,
						metadata: metadata.forCustomer,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.KEYWORD,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.keyword.TOOLTIP,
						metadata: metadata.keyword
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.USED,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.used.TOOLTIP,
						metadata: metadata.used,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.CREATEDAT,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.createdAt.TOOLTIP,
						metadata: metadata.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.CREATEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.createdByUserName.TOOLTIP,
						metadata: metadata.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.changedAt.TOOLTIP,
						metadata: metadata.changedAt
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.CHANGEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialog.column.changedByUserName.TOOLTIP,
						metadata: metadata.changedByUserName
					})
				];
			}
		}
	]
});