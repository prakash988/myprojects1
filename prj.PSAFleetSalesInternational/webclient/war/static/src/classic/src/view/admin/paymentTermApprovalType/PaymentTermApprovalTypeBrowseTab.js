/**
 * Payment Term Approval Type Browse Tab
 *
 * @author bretislav.kindl
 * @since 20.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsPaymentTermApprovalTypeBrowseTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.RowNumberer',
		'PSAFS.component.Button',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel',
		'PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTabController',
		'PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTabModel'
	],

	viewModel: { type: 'psafsPaymentTermApprovalTypeBrowseTabModel' },
	controller: /*  */ 'psafsPaymentTermApprovalTypeBrowseTabController',

	title: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.TITLE,

	modeHolder: true,
	bind: {
		mode: '{tabMode}'
	},

	listeners: {
		render: 'onRefresh'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{data.paymentTermApprovalTypeModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			enableColumnMove: false,
			enableColumnHide: false,
			sortableColumns: false,
			minHeight: 200,
			width: 600,
			border: true,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			tbar: [
				PSAFS.component.Button.createButtonNew({
					handler: 'onBtnCreateNew',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				}),
				PSAFS.component.Button.createButtonDetail({
					handler: 'onBtnDetail',
					modeBehavior: null,
					bind: {
						disabled: '{!selectedRecord}'
					}
				}),
				PSAFS.component.Button.createButtonDelete({
					handler: 'onBtnDelete',
					modeBehavior: null,
					hidden: true,
					bind: {
						behavior: '{removeBtnBehavior}'
					}
				})
			],
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					{
						xtype: 'rownumberer'
					},
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.column.ranking.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.column.ranking.TOOLTIP,
						metadata: metaData.ranking,
						cellTooltip: true,
						width: 120
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.column.paymentTermApprovalAuthorizationGroup.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.column.paymentTermApprovalAuthorizationGroup.TOOLTIP,
						metadata: metaData.paymentTermApprovalAuthorizationGroup,
						renderer: 'paymentTermApprovalAuthorizationGroupRenderer',
						cellTooltip: true,
						flex: 1
					})
				]
			}
		}
	]
});