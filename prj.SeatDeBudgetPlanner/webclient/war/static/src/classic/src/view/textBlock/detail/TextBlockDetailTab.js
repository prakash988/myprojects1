/**
 * Text Block Detail
 *
 * @author bretislav.kindl
 * @since 16.09.2022
 */
Ext.define('SDBP.view.textBlock.detail.TextBlockDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpTextBlockDetailTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel',
		'SDBP.view.textBlock.detail.TextBlockDetailTabController',
		'SDBP.view.textBlock.detail.TextBlockDetailTabViewModel',
		'SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTab',
		'SDBP.view.textBlock.detail.category.TextBlockCategorySubTab'
	],


	viewModel: { type: 'sdbpTextBlockDetailTabModel' },
	controller: /*  */ 'sdbpTextBlockDetailTabController',

	/**
	 * @event datachanged
	 */

	title: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.TITLE,

	modeHolder: true,
	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	listeners: {
		render: 'onRefresh'
	},
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onBtnCreateNew',
			hidden: true,
			bind: {
				permissionLevel: '{textBlockData.tocTextBlockCreationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonCopy({
			handler: 'onBtnCopy',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			hidden: true,
			bind: {
				permissionLevel: '{textBlockData.tocTextBlockCopyingPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{textBlockData.tocTextBlockModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			bind: {
				permissionLevel: '{textBlockData.tocTextBlockDeletionPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			hidden: true,
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'textBlockData',
			requiredFieldMarker: false,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},

			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					autoScroll: true,
					items: [
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 600,
							defaults: {
								labelWidth: 220,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.TOCTEXTBLOCKCODE,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.tocTextBlockCode
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.ACTIVE,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.active,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.TOCTEXTBLOCKCODE1,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.used,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
								},
								{
									xtype: 'bcTextField',
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.KEYWORD,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.keyword
								},
							]
						},

						{
							xtype: 'fieldset',
							title: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.fieldset.VISIBLE_FOR + ':',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 250,
							padding: '8 0 0 40',
							//height: 118,
							defaults: {
								xtype: 'bcCheckBox',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								labelWidth: 120
							},
							items: [
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.FORINTERNAL,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.forInternal,
									permissionLevel: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.isForInternalFieldPermissionLevel,
									margin: '6 0 0 0'
								},
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.FORDEALER,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.forDealer,
									permissionLevel: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.isForDealerFieldPermissionLevel
								},
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.FORCUSTOMER,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.forCustomer,
									permissionLevel: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.isForCustomerFieldPermissionLevel
								}
							]
						},
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							minWidth: 400,
							flex: 1,
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 200
							},
							items: [
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.CREATEDAT,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.createdAt
								},
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.CREATEDBYUSERNAME,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.createdByUserName
								},
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.CHANGEDAT,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.changedAt
								},
								{
									fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.CHANGEDBYUSERNAME,
									metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.changedByUserName
								},
							]
						}]
				},
				//header end

				{
					xtype: 'bcSlaveTabPanel',
					reference: 'slaveTabPanelTextBlock',

					bind: {
						tabPermissions: '{textBlockData}',
					},

					modalTabModification: true,

					tabItems: [
						{
							xtype: 'sdbpTextBlockCategorySubTab',
							tabPermissionName: 'tocCategorySlaveTabPermissionLevel',
						},
						{
							xtype: 'sdbpTocTextBlockPromoteActionBrowseSlaveTab',
							tabPermissionName: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.viewTocTextBlockPromoteActionListPermissionLevel.name
						}
					],
				}
			]
		}
	]
});