/**
 * Promote Action Toc Data Slave Tab
 *
 * @author bretislav.kindl
 * @since 20.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPromoteActionTocDataSlaveTab',

	requires: [
		'BC.IconClassMap',
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocTextBlockItemOTOModel',
		'SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTabController',
		'SDBP.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTabModel'
	],


	viewModel: {
		type: 'sdbpPromoteActionTocDataSlaveTabModel'
	},

	controller: 'sdbpPromoteActionTocDataSlaveTabController',

	title: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.TITLE,

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{tabMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{promoteActionTocData.promoteActionTocDataModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			hidden: true,
			formBind: true,
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			hidden: true,
		}),
		BC.component.Button.createButtonNew({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.ADDBTN,
			handler: 'onBtnAddNewRow',
			hidden: true,
			bind: {
				modeBehavior: '{addNewRowBtnModeBehavior}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDeleteRecord',
			hidden: true,
			bind: {
				modeBehavior: '{deleteBtnModeBehavior}'
			}
		}),
		BC.component.Button.createButtonRefresh({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.upBtn.TEXT,
			handler: 'onUp',
			iconCls: 'btn-icon-arrow-up',
			hidden: true,
			bind: {
				modeBehavior: '{upBtnModeBehavior}'
			}
		}),

		BC.component.Button.createButtonRefresh({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.downBtn.TEXT,
			handler: 'onDown',
			iconCls: 'btn-icon-arrow-down',
			hidden: true,
			bind: {
				modeBehavior: '{downBtnModeBehavior}'
			}
		}),
		BC.component.Button.createButtonReport({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.btn.INTERNALTOC,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			handler: 'generateInternalTocDocument',
			bind: {
				permissionLevel: '{promoteActionTocData.promoteActionTocInternalDocumentGenerationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonReport({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.btn.DEALERTOC,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			handler: 'generateHandelTocDocument',
			bind: {
				permissionLevel: '{promoteActionTocData.promoteActionTocDealerDocumentGenerationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonReport({
			text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.btn.CUSTOMERTOC,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			handler: 'generateCustomerTocDocument',
			bind: {
				permissionLevel: '{promoteActionTocData.promoteActionTocCustomerDocumentGenerationPermissionLevel}'
			}
		}),
		'->'

	],

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			bindToRecord: 'promoteActionTocData',
			//maxHeight: 100,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			//margin: '5 0 0 10',
			//width: '100%',
			items: [

				{
					xtype: 'fieldset',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					maxWidth: 600,
					items: [
						{
							xtype: 'bcTextField',
							labelWidth: 130,
							fieldLabel: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.TOCDESCRIPTION,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							metadata: SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocDataOTOModel.metadata.tocDescription,
						},
					]
				},
				{
					xtype: 'bcGridPanel',
					gridConfig: null,
					bind: {
						store: '{gridStore}',
						selection: '{selectedRecord}'
					},
					flex: 1,
					columns: function () {
						var metadata = SDBP.modelGen.planning.monetary.action.toc.PromoteActionTocTextBlockItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							{ xtype: 'rownumberer' },
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.ACTIVE,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.active.TOOLTIP,
								metadata: metadata.active,
								iconMapper: BC.IconClassMap,
								iconOnly: true,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.TOCCATEGORYNAME,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.tocCategoryName.TOOLTIP,
								metadata: metadata.tocCategoryName,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.TOCTEXTBLOCKCODE,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.tocTextBlockCode.TOOLTIP,
								metadata: metadata.tocTextBlockCode,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.FORMATTEDTEXT,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.formattedText.TOOLTIP,
								metadata: metadata.formattedText,
								cellTooltip: true,
								flex: 1,
								cellWrap: true,
								variableRowHeight: true,
								minWidth: 300,
								renderer: function (value, cell, record) {
									return record.get(metadata.formattedText.name);
								}
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.FORINTERNAL,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.forInternal.TOOLTIP,
								metadata: metadata.forInternal,
								iconMapper: BC.IconClassMap,
								iconOnly: true,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.FORDEALER,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.forDealer.TOOLTIP,
								metadata: metadata.forDealer,
								iconMapper: BC.IconClassMap,
								iconOnly: true,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.FORCUSTOMER,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.forCustomer.TOOLTIP,
								metadata: metadata.forCustomer,
								iconMapper: BC.IconClassMap,
								iconOnly: true,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.CREATEDAT,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.createdAt.TOOLTIP,
								metadata: metadata.createdAt,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.CREATEDBYUSERNAME,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.createdByUserName.TOOLTIP,
								metadata: metadata.createdByUserName,
								cellTooltip: true,
								width: 170
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.CHANGEDAT,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.changedAt.TOOLTIP,
								metadata: metadata.changedAt,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.CHANGEDBYUSERNAME,
								tooltip: SDBP.i18n.text.view.planning.monetary.promoteActionToc.PromoteActionTocDataSlaveTab.column.changedByUserName.TOOLTIP,
								metadata: metadata.changedByUserName,
								cellTooltip: true,
								width: 170
							})];
					}()
				}
			]
		},

	]
});