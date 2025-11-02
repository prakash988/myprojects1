/**
 * MultiSelectorTreeSearch for CarModelSet
 * disables check change for fields, that dont have enabled modification permission
 *
 * @author bretislav.kindl
 * @since 02.08.2023
 */
Ext.define('SDBP.component.multiselector.MultiSelectorSearch.MultiSelectorTreeSearchCarModelSet', {
	extend: 'BC.component.multiselector.MultiSelectorTreeSearch',
	alias: 'widget.sdbpMultiSelectorTreeSearchCarModelSet',

	requires: [
		'SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel'
	],

	/**
	 * @inheritDoc
	 * @return {Object}
	 */
	makeItems: function () {
		return [{
			xtype: 'bcTreePanel',
			reference: 'searchGrid',
			checkPropagation: 'both',
			useDashedCheckbox: true,
			trailingBufferZone: 2,
			leadingBufferZone: 2,
			rootVisible: false,
			cls: 'noIconTree',
			viewConfig: {
				deferEmptyText: false,
				emptyText: this.getEmptyText()
			},
			columns: [{
				xtype: 'treecolumn',
				dataIndex: this.field,
				flex: 1
			}],
			selModel: {
				type: 'bcTreeCheckboxModel',
				pruneRemoved: false,
				mode: 'MULTI',
				column: {
					xtype: 'checkcolumn',
					hidden: true
				},
			},
			listeners: {
				checkchange: function (node, checked, e, eOpts) {
					this.up().checkChange(node, checked, e, eOpts);
				},
				beforecheckchange: function(record) {
					return BC.utils.BehaviorUtils.isEnabled(record.get(SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel.metadata.modificationPermissionLevel.name));
				}
			}
		}];
	},

});