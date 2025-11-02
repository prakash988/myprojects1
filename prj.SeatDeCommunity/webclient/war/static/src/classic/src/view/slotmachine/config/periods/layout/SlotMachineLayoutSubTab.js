/**
 * Implementation of slot machine layout subtab view
 *
 * @author adam.dressler
 * @since 02.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachineSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.dd.DragZone',
		'Ext.dd.DropZone',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'SDSC.component.slotmachine.config.SlotMachineConfigImage',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel',
		'SDSC.view.slotmachine.config.periods.layout.SlotMachineConfigImageListItem',
		'SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTabController',
		'SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTabViewModel'
	],

	controller: 'sdscSlotMachineLayoutSubTabController',
	viewModel: { type: 'sdscSlotMachineLayoutSubTabViewModel' },

	title: SDSC.i18n.text.KEY203,

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{periodRulesMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{layoutModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	// duplicate layout settings to improve scrollbars rendering
	layout: {
		type: 'hbox',
		align: 'left'
	},
	scrollable: true,

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'layoutData',
			markEditableFields: true,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'fieldset',
					reference: 'imageList',
					cls: 'imageList',
					title: SDSC.i18n.text.KEY195,
					height: 510,
					maxHeight: 510,
					width: 580,
					padding: 5,

					getImageListItem: function () {
						return {
							xtype: 'sdscSlotMachineConfigImageListItem'
						}
					},

					listeners: {
						render: function (panel) {
							new Ext.dd.DragZone(panel.body, {
								getDragData: function (e) {
									//instead of adding individual listeners, just delegate the classes which can be dragged
									var sourceEl = e.getTarget(".sdscSlotMachineConfigImage", 10);
									if (sourceEl && !e.getTarget(".x-form-text-field-body", 10)) {
										d = sourceEl.cloneNode(true);
										d.id = Ext.id();
										Ext.fly(d).removeCls('x-form-type-text').removeCls('x-box-item');
										var el = Ext.fly(sourceEl),
											parentComp = el.component.up('panel');

										// Do not use mode behavior which will disable image download in view mode
										// disable drag and drop for view mode like this.
										if (parentComp.getMode() !== BC.utils.BehaviorUtils.modes.view) {
											//this passes data around with the drag
											return {
												ddel: d,
												sourceEl: sourceEl,
												repairXY: el.getXY(),
												comp: el.component,
												parentComp: parentComp
											}
										}
									}
								},

								onDrag: function () {
									this.dragData.comp.blur();
									this.dragData.comp.disable();
								},

								getRepairXY: function () {
									this.dragData.comp.enable();
									return this.dragData.repairXY;
								}
							});

							new Ext.dd.DropZone(panel.body, {

								getTargetFromEvent: function (e) {
									e.preventDefault(); // disable text selection during drag
									var node = e.getTarget(".sdscSlotMachineConfigImage"),
										lastBox = this.el.component.items.items[this.el.component.items.items.length - 1].getBox(),
										mouseY, box;

									if (node) {
										mouseY = e.getY();
										box = Ext.fly(node).getBox();

										if (mouseY > (lastBox.bottom + lastBox.top) / 2) {
											Ext.fly(node).show();
											this.lastNode = Ext.query('.sdscSlotMachineConfigImage')[Ext.query('.sdscSlotMachineConfigImage').length - 1];
											return Ext.query('.sdscSlotMachineConfigImage')[Ext.query('.sdscSlotMachineConfigImage').length - 1];
										}

										if (mouseY < box.bottom) {
											Ext.fly(node).show();
											this.lastNode = node;
											return node;
										}
									}
									if (!node) {
										return this.lastNode;
									}
									return node;
								},

								// On entry into a target node, highlight that node.
								onNodeEnter: function (target, dd, e) {
									e.preventDefault();  // disable text selection during drag

									var tNode = Ext.fly(target),
										lastItem = Ext.query('.sdscSlotMachineConfigImage')[Ext.query('.sdscSlotMachineConfigImage').length - 1],
										lastBox = this.el.component.items.items[this.el.component.items.items.length - 1].getBox();

									if (!tNode) {
										return
									}

									if (e.getY() === (lastBox.bottom + lastBox.top) / 2) {
										lastItem.addCls('highlight-bottom');
									} else {
										tNode.addCls('highlight');
									}
								},

								// On exit from a target node, unhighlight that node.
								onNodeOut: function () {
									this.el.component.items.items.forEach(function (item) {
										item.removeCls('highlight-bottom');
										item.removeCls('highlight');
									})
								},

								notifyOver: function (source, e, data) {
									e.preventDefault();  // disable text selection during drag

									var me = this,
										n = me.getTargetFromEvent(e),
										lastItem = this.el.component.items.items[this.el.component.items.items.length - 1],
										lastBox = this.el.component.items.items[this.el.component.items.items.length - 1].getBox(),
										itemList = this.el.component.items.items,
										removeCssCls = function () {
											itemList.forEach(function (item) {
												item.removeCls('highlight-bottom');
												item.removeCls('highlight');
											})
										};

									if (e.getY() > (lastBox.bottom + lastBox.top) / 2) {
										removeCssCls();
										lastItem.removeCls('highlight');
										lastItem.addCls('highlight-bottom');
									}

									if (e.getY() < (lastBox.bottom + lastBox.top) / 2 && e.getY() > lastBox.top) {
										removeCssCls();
										lastItem.addCls('highlight');
										lastItem.removeCls('highlight-bottom');
									}

									if (!n) { // not over valid drop target
										if (me.lastOverNode) {
											me.onNodeOut(me.lastOverNode, source, e, data);
											me.lastOverNode = null;
										}
										return me.onContainerOver(source, e, data);
									}

									if (me.lastOverNode !== n) {
										if (me.lastOverNode) {
											me.onNodeOut(me.lastOverNode, source, e, data);
										}
										me.onNodeEnter(n, source, e, data);
										me.lastOverNode = n;
									}

									return me.onNodeOver(n, source, e, data);
								},

								//remove the component from the dragged panel and add to this panel
								onNodeDrop: function (target, dd, e, data) {
									e.preventDefault();  // disable text selection during drag
									var tNode = Ext.fly(target),
										parent;

									if (tNode.component && tNode.hasCls('sdscSlotMachineConfigImage')) {
										parent = tNode.component.up();
										var newPosition = parent.items.keys.indexOf(tNode.getId()),
											lastPosition = parent.items.keys.indexOf(data.comp.id);

										data.parentComp.remove(data.comp, false);

										if (newPosition > lastPosition) {
											newPosition--;
										}

										parent.insert(newPosition, data.comp);
									} else {
										data.parentComp.remove(data.comp, false);
										data.parentComp.items.items[0].add(data.comp)
									}

									data.parentComp.items.items[0].items.items.forEach(function (item, index) {
										item.setFieldLabel('#' + (index + 1));
									});


									if (parent && parent.update) {
										parent.update();
									}

									data.comp.enable();
									return true;
								}
							});
						}
					},

					// override header to add plus button
					createLegendCt: function () {
						var me = this;

						return new Ext.container.Container({
							baseCls: me.baseCls + '-header',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							ui: me.ui,
							flex: 1,
							width: me.width - 25,
							style: 'padding-top: 1px',
							id: me.id + '-legend',
							autoEl: 'legend',
							ariaRole: null,
							items: [
								new Ext.Component({ // title value
									html: me.title,
									ui: me.ui,
									style: 'margin-top: 9px; font: 400 14px/20px arial, tahoma, helvetica, sans-serif; color: #919191; padding: 1px 0;',
									cls: me.baseCls + '-header-text',
									ariaRole: 'presentation'
								}), new Ext.Component({ //top border between title and plus button
									ui: me.ui,
									flex: 1,
									html: '<div style="border-bottom:1px solid #bbbbbb;padding-top:10px;margin-left:5px;margin-right:5px"> </div>',
									style: 'margin-top: 9px',
									cls: me.baseCls + '-header-text',
									ariaRole: 'presentation'
								}), { // plus button
									xtype: 'button',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									style: 'border-radius: 50%;', // make it round
									iconCls: 'fa fa-plus',
									handler: 'onAddField'
								}
							],
							ownerCt: me,
							shrinkWrap: true,
							ownerLayout: me.componentLayout
						});
					},
					margin: 5
				},
				{
					xtype: 'fieldset',
					title: SDSC.i18n.text.KEY205,
					padding: 5,
					margin: 5,
					width: 580,
					height: 510,
					maxHeight: 510,
					defaults: {
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						labelWidth: 150,
						width: 565,
						validateOnchange: true,
						allowBlank: false,
						fileField: {
							allowBlank: false
						},
						removeButton: {
							maxHeight: 35,
							style: 'padding-left: 5px; margin-left: 5px'
						}
					},
					items: [{
						xtype: 'sdscSlotMachineConfigImage',
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY185,
						labelWidth: 150,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.slotMachinePanelBackgroundImage
					}, {
						xtype: 'container',
						html: '<span style="font-weight: bold; border-bottom: 1px solid;">' + SDSC.i18n.text.KEY158 + '</span>',
						width: 400
					}, {
						xtype: 'sdscSlotMachineConfigImage',
						height: 40,
						downloadAllowed: true,
						labelWidth: 150,
						fieldLabel: SDSC.i18n.text.KEY173,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.slotMachineBoxBackgroundImage
					}, {
						xtype: 'bcNumberField',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						fieldLabel: SDSC.i18n.text.KEY148,
						fieldStyle: 'text-align:right;',
						bindOn: 'both',
						width: 210,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.slotMachineX
					}, {
						xtype: 'bcNumberField',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						bindOn: 'both',
						width: 210,
						fieldStyle: 'text-align:right;',
						fieldLabel: SDSC.i18n.text.KEY166,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.slotMachineY
					}, {
						xtype: 'container',
						html: '<span style="font-weight: bold; border-bottom: 1px solid;">' + SDSC.i18n.text.KEY193 + '</span>',
						width: 400
					}, {
						xtype: 'sdscSlotMachineConfigImage',
						height: 40,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY144,
						labelWidth: 150,
						value: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverImage,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverImage
					}, {
						xtype: 'sdscSlotMachineConfigImage',
						height: 40,
						downloadAllowed: true,
						bindOn: 'both',
						fieldLabel: SDSC.i18n.text.KEY183,
						labelWidth: 150,
						value: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverAnimation,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverAnimation
					}, {
						xtype: 'bcNumberField',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						bindOn: 'both',
						width: 210,
						fieldStyle: 'text-align:right;',
						fieldLabel: SDSC.i18n.text.KEY151,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverX
					}, {
						xtype: 'bcNumberField',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						bindOn: 'both',
						width: 210,
						fieldStyle: 'text-align:right;',
						fieldLabel: SDSC.i18n.text.KEY166,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverY
					}, {
						xtype: 'bcNumberField',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						bindOn: 'both',
						width: 210,
						fieldStyle: 'text-align:right;',
						fieldLabel: SDSC.i18n.text.KEY152,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTOModel.metadata.leverStartDelay
					}]
				}
			]
		}
	]
});
