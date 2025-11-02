/**
 * Anfrage detail tab view
 *
 * @author roman.klimes
 * @since 01.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmAnfrageDetailTab',

	requires: [
		'BC.component.form.BooleanIconDisplayField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.CommonUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.component.form.UserDateInfoContainer',
		'HDSM.i18n',
		'HDSM.view.anfrage.detail.AnfrageDetailTabController',
		'HDSM.view.anfrage.detail.AnfrageDetailTabViewModel',
		'HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTab'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.view.anfrage.detail.AnfrageStatusDialog',
		'HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTab',
		'HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTab',
		'HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTab'
	],

	viewModel: {
		type: 'hdsmAnfrageDetailTabViewModel'
	},
	controller: 'hdsmAnfrageDetailTabController',

	modeHolder: true,

	bind: {
		title: '{title}',
		mode: '{masterTabMode}'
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
		// {
		// 	xtype: 'button',
		// 	//text:HDSM.i18n.text.ANFRAGE_ANFRAGEDETAILTAB_ENTSPERREN,
		// 	handler: 'onEntsperrenClick',
		// 	bind: {
		// 		iconCls: '{entsperrenIconCls}',
		// 		modeBehavior: '{mbEntsperrenButton}',
		// 		text: '{entsperrenTitle}'
		// 	}
		// },
		// {
		// 	xtype: 'button',
		// 	iconCls: 'icon-button-status',
		// 	//text:HDSM.i18n.text.kfz.dlg.anfrage.TITLE,
		// 	handler: 'onAnfrageChange',
		// 	bind: {
		// 		modeBehavior: '{anfrageModeBehavior}'
		// 	}
		// },
		// BC.component.Button.createButtonLogin(
		// 	{
		// 		handler: 'onFsAgSendMail',
		// 		text: 'Email FS-AG',
		// 		hidden: true,
		// 		bind: {
		// 			modeBehavior: '{fsAgModeBehavior}'
		// 		}
		// 	}
		// ),


		{
			xtype: 'button',
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Kulanz##"),
			handler: 'onKulanzChange',
			hidden: true,
			bind: {
				modeBehavior: '{kulanzModeBehavior}'
			}
		},
		BC.component.Button.createButtonStatus(
			{
				handler: 'onStatusChange',
				hidden: true,
				bind: {
					modeBehavior: '{statusModeBehavior}'
				}
			}
		),
		BC.component.Button.createButtonEdit(
			{
				handler: 'onEdit',
				hidden: true,
				bind: {
					modeBehavior: '{bearbeitenButtonModeBehavior}'
				}
			}
		),
		BC.component.Button.createButtonSave({ hidden: false, handler: 'onSave' }),
		BC.component.Button.createButtonCancel({ hidden: false, handler: 'onCancel' })
	],

	lazyItems: [
		{
			xtype: 'hdsmAnfrageStatusDialog',
			lazyConfigName: 'statusDialog'
		},
		// {
		// 	xtype: 'bcDialogWindow',
		// 	layout: 'fit',
		// 	modal: true,
		// 	constrain: true,
		// 	//title:HDSM.i18n.text.ANFRAGETYP_ANDERN,
		// 	lazyConfigName: 'anfragetypDialog',
		//
		// 	items: [{
		// 		xtype: 'bcFormPanel',
		// 		bindToRecord: 'dataAnfrage',
		// 		markEditableFields: true,
		// 		layout: 'vbox',
		// 		defaults: {
		// 			defaultBindProperty: 'selection',
		// 			forceSelection: true,
		// 			labelWidth: 130,
		// 			width: 400
		// 		},
		// 		items: [{
		// 			xtype: 'bcKeyValueCombo',
		// 			//fieldLabel:HDSM.i18n.text.ANFRAGETYP,
		// 			metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp,
		// 			allowBlank: false,
		// 			editable: false,
		// 			bind: {
		// 				store: '{anfragetypComboStore}'
		// 			},
		// 			listeners: {
		// 				change: 'onBereichAnfrageTypChange'
		// 			}
		// 		},
		// 			// 	{
		// 			// 	xtype: 'bcLocalizedEnumCombo',
		// 			// 	fieldLabel:HDSM.i18n.text.anfrage.field.bereich.LABEL,
		// 			// 	enumName:HDSM.EnumMetadata.anfrage.AnfrageAnlassBereich.systemName,
		// 			// 	metadata:HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bereich,
		// 			// 	allowBlank: false,
		// 			// 	editable: false,
		// 			// 	listeners: {
		// 			// 		change: 'onBereichAnfrageTypChange'
		// 			// 	}
		// 			// },
		// 			{
		// 				xtype: 'bcKeyValueCombo',
		// 				//fieldLabel:HDSM.i18n.text.ANFRAGE_ANLASS,
		// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anlass,
		// 				queryCaching: false,
		// 				allowBlank: false,
		// 				editable: false,
		// 				bind: {
		// 					store: '{anlassComboStore}'
		// 				}
		// 			}],
		// 		buttons: [
		// 			BC.component.Button.createButtonOk({
		// 				modeBehavior: null,
		// 				handler: 'onAnfragetypDialogOk',
		// 				formBind: true
		// 			}),
		// 			BC.component.Button.createButtonCancel({
		// 				modeBehavior: null,
		// 				handler: 'onAnfragetypDialogCancel'
		// 			})]
		// 	}]
		// }
	],

	items: [{
		xtype: 'bcFormPanel', // detail-header
		bindToRecord: 'dataAnfrage',
		layout: 'hbox',
		scrollable: true,
		fieldDefaults: {
			labelStyle: 'padding-top: 0'
		},
		defaults: {
			xtype: 'container',
			layout: 'vbox',
			// layout: {
			// 	type: 'vbox',
			// 	align: 'stretch'
			// },
			margin: '0 10 0 0',
			flex: 1
		},
		items: [
			{
				//detail-header-left
				margin: '0 20 0 0',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 100,
					tooltip: true
				},
				items: [{
					fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageDetailTab|Anfrage##"),
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageNumberAndTyp
				}, {
					fieldLabel: BC.i18n.text.common.common.dealer.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.haendlerName
				}, {
					fieldLabel: HDSM.i18n.text.lw.field.label.HAENDLERGRUPPE,
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.hdlGrpName
				}]
			}, {
				//detail-header-center
				defaults: {
					labelWidth: 120
				},
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageDetailTab|Region / Distrikt##"),
						defaultBindProperty: null,
						tooltip: true,
						bind: {
							value: '{regionGebiet}'
						}
					},
					{
						xtype: 'hdsmUserDateInfoContainer',
						nameMetadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.createUserFullName,
						dateMetadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.createDate,
						isChange: false,
						tooltip: true,
						margin: '0 0 12 0',
						//minWidth: 350
					}
					, {
						xtype: 'hdsmUserDateInfoContainer',
						nameMetadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.changeUserFullName,
						dateMetadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.changeDate,
						isChange: true,
						tooltip: true,
						//minWidth: 350
					}
				]
			},
			{
				//detail-header-right
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 80,
					tooltip: true,
					renderer: BC.utils.CommonUtils.keyValueItemRenderer()
				},
				items: [{
					fieldLabel: BC.i18n.text.common.btn.status.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.status
				}, {
					fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageDetailTab|Zuständig##"),
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.zustaendig
				}, {
					fieldLabel: BC.i18n.text.common.field.worker.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bearbeiter,
				}]
			},
			{
				xtype: 'container',
				margin: '0 0 0 20',
				layout: {
					type: 'fit'
				},
				items: [{
					xtype: 'bcBooleanIconDisplayField',
					metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.istAnfrage,
					reference: 'iconIsAnfrage',
					falseCls: 'anfragen-icon-anfrage',
					flex: 1,
					trueCls: null
				}]
			}
		] // detail header - end
	}, {
		xtype: 'bcSlaveTabPanel',
		reference: 'slaveTabPanel',
		flex: 1,
		bind: {
			defaultActiveTabPermissionName: '{defaultActiveTabPermissionName}',
			tabPermissions: '{permissions}'
		},
		plugins: {
			ptype: 'bcRefreshManagerPlugin',
			xtypeDependencyMap: {
				hdsmAnfrageGrundlagenSubTab: ['hdsmAnfrageWertigkeitSubTab'],
				hdsmAnfrageFreigabeSubTab: ['hdsmAnfrageWertigkeitSubTab']
			},
			eventDependencyMap: {
				bereichChange: 'refresh',
				datachanged: 'refresh',
				recordChange: 'refresh'
			}
		},
		tabItems: [
			{
				xtype: 'hdsmAnfrageGrundlagenSubTab',
				tabPermissionName: 'GRUNDLAGEN_SUBTAB'
			}, {
				xtype: 'hdsmAnfrageFreigabeSubTab',
				tabPermissionName: 'FREIGABE_SUBTAB'
			}, {
				xtype: 'hdsmAnfrageWertigkeitSubTab',
				tabPermissionName: 'KULANZ_SUBTAB'
			}, {
				xtype: 'hdsmAnfrageHistorieSubTab',
				tabPermissionName: 'HISTORIE_SUBTAB'
			}
		]
	}]
});