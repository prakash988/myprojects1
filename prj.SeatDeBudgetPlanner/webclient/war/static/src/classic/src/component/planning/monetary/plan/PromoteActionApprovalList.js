/**
 * Promote action Approval state
 *
 * @author priyanka.khatawate
 * @since 02-04-2020
 */
Ext.define('SDBP.component.planning.monetary.plan.PromoteActionApprovalList', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdbpPromoteActionApprovalList',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.DisplayField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.data.proxy.Memory',
		'SDBP.EnumMetadata',
		'SDBP.IconClassMap',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.plan.PromoteActionApprovalItemOTOModel',
		'SDBP.modelGen.planning.monetary.action.plan.PromoteActionApprovalStateModificationDataITOModel'
	],

	/**
	 * @event promoteActionApprovalStateModified fires when the approval state was changed
	 * @param {Number} promoteActionSectionApprovalId
	 * @param {String} approvalState new approval state
	 * @param {Number} changeTimestamp change timestamp
	 *
	 */

	config: {
		approvalList: null
	},

	setApprovalList: function (val) {
		if (!this.rendered) {
			this.on({ afterrender: this.setApprovalList.bind(this, val), single: true });
			return;
		}

		const grid = this.down('#approvalList');
		grid.getStore().loadRawData(val);
	},


	width: '100%',
	height: 250,

	initComponent: function () {
		this.items = [
			{
				xtype: 'bcDisplayField',
				labelSeparator: "",
				fieldLabel: SDBP.i18n.text.FREIGABE,
				defaultBindProperty: null,
				margin: '0 0 10 0'
			},
			this.resolveApprovalGrid()
		];
		this.callParent(arguments);
	},

	resolveApprovalGrid: function () {
		const me = this;

		return {
			xtype: 'bcGridPanel',
			border: true,
			height: 210,
			store: {
				type: 'bcGridStore',
				model: 'SDBP.modelGen.planning.monetary.action.plan.PromoteActionApprovalItemOTOModel',
				proxy: { type: 'memory' }
			},
			itemId: 'approvalList',
			plugins: [
				{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					listeners: {

						beforeedit: function (editor, e) {
							if (editor.grid.getMode() === BC.utils.BehaviorUtils.modes.edit ||
								e.record.data.promoteActionApprovalStateModificationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
								return false;
							}
						},

						edit: function (editor, e) {
							const promoteActionSectionApprovalId = e.record.data.promoteActionSectionApprovalId,     // promoteActionSectionApprovalId
								promoteActionApprovalState = e.record.data.promoteActionApprovalState.promoteActionApprovalState,//promoteActionApprovalState
								changeTimestamp = e.record.data.changeTimestamp;// changeTimestamp
							me.fireEvent('promoteActionApprovalStateModified', promoteActionSectionApprovalId, promoteActionApprovalState, changeTimestamp)
						}
					},

					/**
					 * @inheritDoc
					 */
					getObjectRecordValue: function (recordValue, editorValue) {
						recordValue[SDBP.modelGen.planning.monetary.action.plan.PromoteActionApprovalStateModificationDataITOModel.metadata.promoteActionApprovalState.name] = editorValue;
						return recordValue;
					}
				}
			],
			columns: function () {
				const getCol = BC.utils.ClassicGridUtils.getColumnByType,
					fApprovalItemOTO = SDBP.modelGen.planning.monetary.action.plan.PromoteActionApprovalItemOTOModel.metadata;

				return [
					getCol({
						text: SDBP.i18n.text.ENTSCHEIDUNG,
						metadata: fApprovalItemOTO.promoteActionApprovalState,
						align: 'center',
						resizable: false,
						editor: {
							xtype: 'bcLocalizedEnumCombo',
							forceSelection: true,
							//iconMapper: SDBP.IconClassMap,
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionApprovalState.systemName,
							fieldStyle: 'text-align:left;',
							allowBlank: false
						},
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
						renderer: me.approvalStateColumnRenderer.bind(me)
					}),
					getCol({
						text: SDBP.i18n.text.FREIGABE_NOTWENDIG_VOR,
						metadata: fApprovalItemOTO.userRole,
						width: 200
					}),
					getCol({
						text: SDBP.i18n.text.ERFASST_DURCH,
						metadata: fApprovalItemOTO.changeByUserName
					}),
					getCol({
						text: SDBP.i18n.text.ERFASST_AM,
						metadata: fApprovalItemOTO.changeAt
					}),
					getCol({
						text: SDBP.i18n.text.FREIGABE_IN_VERSION,
						metadata: fApprovalItemOTO.approvedInVersionNumber
					})
				];
			}
		};
	},


	approvalStateColumnRenderer: function (value, metaData, record) {
		if (record.data.promoteActionApprovalStateModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.style = "height:20px;background-position: right center !important;";
			metaData.tdCls += ' myEditCls';
		}

		let newValue = value;
		if (Ext.isObject(value)) {
			const iconMapper = SDBP.IconClassMap,
				iconId = value.id,
				dataType = SDBP.EnumMetadata.planning.monetary.PromoteActionApprovalState.systemName;
			let iconMapperClass;

			if (Ext.isObject(iconMapper[dataType].items[iconId])) {
				iconMapperClass = iconMapper[dataType].items[iconId].iconClass;
				newValue = '<div data-qtip="' + value.text + '"><i class="' + iconMapperClass + '"></i></div>';
			}
		}
		return newValue;
	}
});
