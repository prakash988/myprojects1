/**
 * Customer Category Structure Detail Tab
 *
 * @author bretislav.kindl
 * @since 14.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCustomerCategoryStructureDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.plugin.TreeViewDragDrop',
		'SDBP.component.main.MainSubMenu',
		'SDBP.component.planning.monetary.statistics.TreeGrid',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel',
		'SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTabController',
		'SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTabViewModel',
		'VWG.component.HeaderContainer'
	],

	controller: 'sdbpCustomerCategoryStructureDetailTabController',
	viewModel: { type: 'sdbpCustomerCategoryStructureDetailTabViewModel' },

	title: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.TITLE,
	modeHolder: true,
	bind: {
		title: '{title}',
		mode: '{tabMode}'
	},

	listeners: {
		render: 'onRefresh'
	},

	lazyItems: [
		{
			xtype: 'sdbpMainSubMenu',
			lazyConfigName: 'treepanelContextMenu',
			renderTo: document.body,
			items: [
				{
					text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.contextMenu.CREATE_NEW_KANAL,
					indent: false,
					hidden: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					listeners: {
						click: 'onCreateChannel'
					},
					bind: {
						permissionLevel: '{customerCategoryStructureMemberCreationPermissionLevel}'
					}
				},
				{
					text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.contextMenu.CREATE_NEW_CATEGORY,
					indent: false,
					hidden: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					listeners: {
						click: 'onCreateCategorie'
					},
					bind: {
						permissionLevel: '{customerCategoryStructureMemberCreationPermissionLevel}'
					}
				}, {
					text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.contextMenu.EDIT,
					indent: false,
					hidden: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					listeners: {
						click: 'onOpenContextMenuDialogEdit'
					},
					bind: {
						permissionLevel: '{customerCategoryStructureMemberModificationPermissionLevel}'
					}

				}, {
					text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.contextMenu.DEACTIVATED_ADS,
					indent: false,
					hidden: true,
					listeners: {
						click: 'onShowInvalidListMembers'
					},
					/* TODO: to add suitable permissionLevel  */

				}, {
					text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.contextMenu.DELETE,
					indent: false,
					hidden: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					listeners: {
						click: 'onDeleteListMember'
					},
					bind: {
						permissionLevel: '{customerCategoryStructureMemberDeletionPermissionLevel}'
					}

				}
			]
		},
	],

	bbar: [
		'->',
		//TODO 16.08.2023 implement excel export once it is implemented on BL (permission and json method missing)
		// BC.component.Button.createButtonExport({
		// 	handler: 'onBtnExport',
		// 	modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		// 	hidden: true,
		// 	// bind: {
		// 	// 	permissionLevel: '{detailData.customerCategoryStructureCopyingPermissionLevel}'
		// 	// }
		// }),
		//TODO 17.08.2023 implement planung button once it is implemented on BL (permission and json method missing)
		BC.component.Button.createButtonExport({
			text: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.btn.text.DEFINE_PLANNING_LEVELS,
			handler: 'onBtnStructurePlanning',
			iconCls: 'fa fa-list',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			hidden: true,
			bind: {
				permissionLevel: '{detailData.customerCategoryStructurePlanningLevelModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonCopy({
			handler: 'onBtnCopy',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			hidden: true,
			bind: {
				permissionLevel: '{detailData.customerCategoryStructureCopyingPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{detailData.customerCategoryStructureModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			bind: {
				permissionLevel: '{detailData.customerCategoryStructureDeletionPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'vwgHeaderContainer',
			bindToRecord: 'detailData',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'container',
				flex: 1,
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 140
				}
			},
			items: [
				{
					items: [
						{
							fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.header.CUSTOMERSTRUCTURENAME,
							metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.customerStructureVersion
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.header.CUSTOMERCATEGORYSTRUCTURESTATE,
							metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel.metadata.customerCategoryStructureState,
							maxWidth: 350,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							forceSelection: true,
							editable: false,
							bind: {
								store: '{structureStateStore}'
							}
						},
					]
				}
			]
		},
		{
			xtype: 'sdbpTreeGrid',
			reference: 'treeGrid',
			flex: 1,
			cls: 'noTreeIcon',
			useArrows: true,
			rowLines: true,
			enableColumnMove: false,
			enableColumnHide: false,
			enableColumnResize: false,
			sortableColumns: false,
			enableLocking: true,
			columnLines: true,
			bind: {
				store: '{treeStore}'
			},
			listeners: {
				cellcontextmenu: 'onTreePanelContextMenu',
				celldblclick: 'onTreeCellDoubleClick',
				beforedrop: 'onBeforeDrop',
				drop: 'onDrop'
			},

			viewConfig: {
				forceFit: false,
				plugins: [{
					ptype: 'treeviewdragdrop',
					pluginId: 'gridviewdragdrop-customer-category-structure',
				}],
			},
			columns: []
		}
	]
});