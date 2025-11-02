/**
 * Anfrage detail - Anfrage subtab view
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmAnfrageWertigkeitSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.component.grid.GridPanel',
		'BC.component.grid.column.RowNumbererColumn',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.anfrage.KulanzTabInfoOTOModel',
		'HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabController',
		'HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabViewModel'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel'
	],


	viewModel: {
		type: 'hdsmAnfrageWertigkeitSubTabViewModel'
	},
	controller: 'hdsmAnfrageWertigkeitSubTabController',

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},
	listeners: {
		refresh: 'onRefresh',
		render: 'onRefresh',
		collectdata: 'onCollectData'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Kulanz##"),

	//config: {
	//vfwDetailConfig: { xtype: 'hdsmVfwPlanerSeatDetailTab' },
	//lbDetailConfig: { xtype: 'hdsmLbPlaner2017DetailTab' },
	// Note: The vorgang browse tab is used for qualifikation (Q-anträge) here,
	// but keep in mind it is used also for I-Anträge, it is common browse for both
	//qualifikationBrowseConfig: { xtype: 'hdsmVorgangBrowseTab' }
	//},

	layout: 'fit',

	lazyItems: [{
		xtype: 'bcDialogWindow',
		layout: 'fit',
		modal: true,
		constrain: true,
		modeHolder: true,
		bind: {
			title: '{freigabeDialogTitle}',
			mode: '{freigabeDialogMode}'
		},
		lazyConfigName: 'freigabeDialog',

		items: [{
			xtype: 'bcFormPanel',
			bindToRecord: 'selectedFreigabeRecord',
			markEditableFields: true,
			defaults: {
				defaultBindProperty: 'selection',
				labelWidth: 170,
				width: 350,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			},
			items: [{
				xtype: 'bcKeyValueCombo',
				//fieldLabel: HDSM.i18n.text.anfrage.field.freigabeNotwendigVon.LABEL,
				metadata: HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.benutzerGrp,
				forceSelection: true,
				allowBlank: false,
				editable: false,
				bind: {
					store: '{benutzerGrpComboStore}',
					modeBehavior: '{modifyFieldsModeBehavior}'
				}
			}, {
				xtype: 'bcLocalizedEnumCombo',
				//fieldLabel: HDSM.i18n.text.anfrage.field.entscheidung.LABEL,
				metadata: HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.einzelfreigabe,
				enumName: HDSM.EnumMetadata.common.TrueFalseUndefined.systemName,
				forceSelection: true,
				editable: false,
				bind: {
					modeBehavior: '{entscheidungModeBehavior}'
				}

			}],
			buttons: [
				BC.component.Button.createButtonOk({
					formBind: true,
					handler: 'onFreigabeDialogOk'
				}),
				BC.component.Button.createButtonCancel({
					handler: 'onFreigabeDialogCancel'
				})]
		}]
	}],

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'dataAnfrage',
		markEditableFields: true,
		scrollable: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
		},
		items: [{
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'fieldset',
					flex: 1,
					margin: 8
				},
				flex: 1,
				margin: '0 16 0 0',
				items: [{
					title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.grid.freigaben||Notwendige Freigaben##"),
					layout: 'fit',
					items: [{
						xtype: 'bcGridPanel',
						width: 600,
						scrollable: true,
						plugins: [{
							ptype: 'bcCellEditingPlugin',
							/**
							 * @inheritDoc
							 */
							getObjectRecordValue: function (recordValue, editorValue) {
								var text;
								switch (editorValue) {
									case HDSM.EnumMetadata.common.TrueFalseUndefined.constants.TRUE.name:
										text = 'Ja';
										break;
									case HDSM.EnumMetadata.common.TrueFalseUndefined.constants.FALSE.name:
										text = 'Nein';
										break;
									case HDSM.EnumMetadata.common.TrueFalseUndefined.constants.UNDEFINED.name:
										text = 'Offen';
										break;
								}
								return { id: editorValue, text: text };
							},
							clicksToEdit: 1,
							listeners: {
								beforeedit: 'onBeforeEntscheidungEdit',
								edit: 'onEntscheidungEdit'
							}
						}],
						tbar: [
							BC.component.Button.createButtonNew({
								handler: 'onNewFreigabeDetail',
								modeBehavior: null,
								text: null,
								hidden: true,
								bind: {
									hidden: '{freigabenAddButtonsHidden}'
								}
							}),
							BC.component.Button.createButtonDelete({
								handler: 'onDeleteFreigabeDetail',
								modeBehavior: null,
								disabled: true,
								text: null,
								hidden: true,
								bind: {
									disabled: '{freigabenButtonsBehavior.disabled}',
									hidden: '{freigabenButtonsBehavior.hidden}'
								}
							}),
							BC.component.Button.createButtonEdit({
								handler: 'onEditFreigabeDetail',
								modeBehavior: null,
								disabled: true,
								text: null,
								hidden: true,
								bind: {
									disabled: '{freigabenButtonsBehavior.disabled}',
									hidden: '{freigabenButtonsBehavior.hidden}'
								}
							})
						],
						bind: {
							store: '{freigabeStore}',
							selection: '{selectedFreigabeRecord}',
							//hidden: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.isRestrictedLayout.name + '}'
						},
						columns: function () {
							const itemOTO = HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata,
								getCol = BC.utils.ClassicGridUtils.getColumnByType;

							return [{
								xtype: 'bcRowNumbererColumn'
							},
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.grid.col|Entscheidung##"),
									width: 115,
									align: 'center',
									metadata: itemOTO.einzelfreigabe,
									editor: {
										xtype: 'bcLocalizedEnumCombo',
										metadata: itemOTO.einzelfreigabe,
										enumName: HDSM.EnumMetadata.common.TrueFalseUndefined.systemName,
										forceSelection: true,
										editable: false,
										listeners: {
											focus: function () {
												this.onTriggerClick();
											},
											select: 'onEntscheidungSelect'
										}
									},
									renderer: 'onEntscheidungRender'
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.grid.col|Freigabe not wendig von##"),
									width: 190,
									metadata: itemOTO.benutzerGrp,
									renderer: BC.utils.CommonUtils.keyValueItemRenderer()
								}),
								getCol({
									text: BC.i18n.text.common.grid.col.filledBy.TITLE,
									width: 120,
									metadata: itemOTO.benutzerAlsErfasstVon
								}),
								getCol({
									text: BC.i18n.text.common.grid.col.createDate.TITLE,
									width: BC.utils.ComponentConstants.design.DATE_TIME_COL_WIDTH,
									metadata: itemOTO.datumErfasstAm
								})
							];
						},
						listeners: {
							itemdblclick: 'onDblFreigabeClick'
						}
					}]
				}, {
					title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfragetyp.grid.col.loesung.TITLE||Lösung##"),
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					padding: 16,
					items: [
						{
							xtype: 'bcComboBox',
							metadata: HDSM.modelGen.anfrage.KulanzTabInfoOTOModel.metadata.kulanzAnlassLoesung,
							defaultBindProperty: null,
							forceSelection: true,
							editable: false,
							labelWidth: 140,
							maxWidth: 815,
							bind: {
								store: '{loesungComboStore}',
								modeBehavior: '{modifyFieldsModeBehavior}',
								selection: '{kulanzAnlassLoesung}'
							},
							listeners: {
								change: 'onTextbausteineChange'
							}
						}
						, {
							xtype: 'bcTextArea',
							metadata: HDSM.modelGen.anfrage.KulanzTabInfoOTOModel.metadata.loesung,
							defaultBindProperty: null,
							padding: '5 0 5 0',
							flex: 1,
							bind: {
								modeBehavior: '{modifyFieldsModeBehavior}',
								value: '{loesung}'
							}
						}
					]
				}
				]
			},
				// 	{
				// 	xtype: 'container',
				// 	layout: {
				// 		type: 'vbox',
				// 		align: 'stretch'
				// 	},
				// 	flex: 2,
				// 	items: [{
				// 		xtype: 'fieldset',
				// 		layout: {
				// 			type: 'hbox',
				// 			align: 'stretch'
				// 		},
				// 		scrollable: true,
				// 		width: 1124,
				// 		margin: '0 0 16 0',
				// 		items: [{
				// 			xtype: 'container',
				// 			style: 'padding-right:20px;',
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'stretch'
				// 			},
				// 			defaults: {
				// 				labelWidth: 80,
				// 				width: 230
				// 			},
				// 			items: [{
				// 				xtype: 'bcNumberField',
				// 				//fieldLabel: BC.i18n.text.common.field.year.LABEL,
				// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.jahr,
				// 				bindOn: 'both',
				// 				bind: {
				// 					modeBehavior: '{modifyFieldsModeBehavior}'
				// 				}
				// 			}, {
				// 				xtype: 'bcTextField',
				// 				bindOn: 'both',
				// 				margin: '5 0 0 0',
				// 				//fieldLabel: HDSM.i18n.text.anfrage.field.zeitraum.LABEL,
				// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.zeitraum,
				// 				bind: {
				// 					modeBehavior: '{modifyFieldsModeBehavior}'
				// 				}
				// 			}]
				// 		}, {
				// 			xtype: 'container',
				// 			defaults: {
				// 				labelWidth: 190,
				// 				width: 400
				// 			},
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'stretch'
				// 			},
				// 			items: [{
				// 				xtype: 'bcNumberField',
				// 				fieldLabel: 'Wertigkeit der Anfrage', // label is bound from BL below
				// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.wertigkeit,
				// 				bind: {
				// 					modeBehavior: '{wertigkeitModeBehavior}',
				// 					fieldLabel: '{wertigkeitTitle}'
				// 				}
				// 			}, {
				// 				xtype: 'bcNumberField',
				// 				margin: '5 0 5 0',
				// 				//fieldLabel: HDSM.i18n.text.anfrage.field.zusaetzlicherBudgetbedarf.LABEL,
				// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.zusatzlicherBudgetBedarf,
				// 				bind: {
				// 					modeBehavior: '{modifyFieldsModeBehavior}'
				// 				}
				// 			}, {
				// 				xtype: 'bcNumberField',
				// 				//fieldLabel: HDSM.i18n.text.anfrage.field.anfragebetragFuerHdl.LABEL,
				// 				metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.haendlerBetrag,
				// 				bind: {
				// 					modeBehavior: '{modifyFieldsModeBehavior}'
				// 				}
				// 			}]
				// 		}, {
				// 			xtype: 'container',
				// 			defaults: {
				// 				hideLabel: true,
				// 				width: 20,
				// 				padding: '4 0 0 2'
				// 			},
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'stretch'
				// 			},
				// 			items: [{
				// 				xtype: 'label',
				// 				flex: 1
				// 			}, {
				// 				xtype: 'label',
				// 				margin: '5 0',
				// 				flex: 1,
				// 				text: BC.i18n.text.common.item.moneyChar.TEXT
				// 			}, {
				// 				xtype: 'label',
				// 				flex: 1,
				// 				text: BC.i18n.text.common.item.moneyChar.TEXT
				// 			}]
				// 		}, {
				// 			xtype: 'container',
				// 			hidden: true,
				// 			bind: {
				// 				hidden: '{wizard}'
				// 			},
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'stretch'
				// 			},
				// 			items: [{
				// 				xtype: 'bcLocalizedEnumCombo',
				// 				hidden: true,
				// 				forceSelection: true,
				// 				editable: false,
				// 				defaultBindProperty: null,
				// 				bind: {
				// 					value: '{betrachtung}',
				// 					hidden: '{!isBetrachtungVisible}'
				// 				},
				// 				value: {
				// 					id: HDSM.EnumMetadata.anfrage.AnfrageBetrachtung.constants.EINZELBETRIEB.name,
				// 					text: 'Einzelbetrieb'
				// 				},
				// 				//fieldLabel: HDSM.i18n.text.anfrage.field.betrachtung.LABEL,
				// 				enumName: HDSM.EnumMetadata.anfrage.AnfrageBetrachtung.systemName,
				// 				modeBehavior: null,
				// 				listeners: {
				// 					select: 'onRefresh'
				// 				}
				// 			}]
				// 		}]
				// 	}, {
				// 		xtype: 'fieldset',
				// 		hidden: true,
				// 		bind: {
				// 			hidden: '{wizard}'
				// 		},
				// 		layout: {
				// 			type: 'hbox',
				// 			align: 'left'
				// 		},
				// 		scrollable: true,
				// 		items: [{
				// 			xtype: 'container',
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'left'
				// 			},
				// 			items: [{
				// 				xtype: 'label',
				// 				style: 'padding-top:15px; padding-bottom:5px;',
				// 				bind: {
				// 					text: '{anfragequote}'
				// 				}
				// 			}, {
				// 				xtype: 'hdsmAnfrageBlueGrid',
				// 				bind: {
				// 					title: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bereich.name + '.' +
				// 						BC.modelGen.LocalizedEnumOTOModel.metadata.text.name + '}',
				// 					store: '{wertigkeitStore}'
				// 				},
				// 				width: 940
				// 			}, {
				// 				xtype: 'bcDisplayField',
				// 				//fieldLabel: HDSM.i18n.text.anfrage.field.datenstand.LABEL,
				// 				style: 'padding-top:15px;',
				// 				defaultBindProperty: null,
				// 				bind: {
				// 					value: '{datenstand}'
				// 				}
				// 			}]
				// 		}, {
				// 			xtype: 'fieldset',
				// 			style: 'padding-left:25px; padding-top:60px;',
				// 			layout: {
				// 				type: 'vbox',
				// 				align: 'left'
				// 			},
				// 			defaults: {
				// 				xtype: 'bcDisplayField',
				// 				defaultBindProperty: null,
				// 				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
				// 				renderer: 'onValueRender'
				// 			},
				// 			items: [{
				// 				value: HDSM.i18n.text.anfrage.item.zumVfwPlaner.TEXT,
				// 				bind: {
				// 					modeBehavior: '{vfwLinkModeBehavior}'
				// 				}
				// 			}, {
				// 				value: HDSM.i18n.text.anfrage.item.zumLbPlaner.TEXT,
				// 				bind: {
				// 					modeBehavior: '{lbLinkModeBehavior}'
				// 				}
				// 			}, {
				// 				value: HDSM.i18n.text.anfrage.item.zurQualifikation.TEXT,
				// 				bind: {
				// 					modeBehavior: '{qualiLinkModeBehavior}'
				// 				}
				// 			}]
				// 		}]
				// 	}]
				// }
			]
		}]
	}]
});