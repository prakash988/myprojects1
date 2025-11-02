/**
 * Tree Grid with expandable nodes
 *
 * @author ilja.meleskevic
 * @since 22/12/2023
 */
Ext.define('PSAFS.component.tree.ExpandableTreePanel', {
	extend: 'PSAFS.component.tree.TreePanel',
	alias: 'widget.psafsExpandableTreePanel',

	/**
	 * True to use a special dash icon for parent checkbox in case some childs are checked, but not all
	 */
	useDashedCheckbox: false,

	/**
	 * @inheritDoc
	 */
	initComponent: function () {
		let me = this,
			columns = me.columns,
			viewConfig = me.viewConfig;

		// allow function type for columns property and implement default scope for this property
		// if (Ext.isFunction(columns)) {
		// 	columns = columns.call(me);
		// }

		if (me.useDashedCheckbox) {
			let getRowClass = viewConfig.getRowClass;
			viewConfig = Ext.apply(viewConfig, {
				getRowClass: (record, rowIndex, rowParams, store) => {
					let cls = '';
					if (Ext.isFunction(getRowClass)) {
						cls = getRowClass(record, rowIndex, rowParams, store);
					}
					return record.get('checkboxDash') ? Ext.isEmpty(cls) ?
						'checkbox-dash' : `checkbox-dash ${cls}` : cls;
				}
			});
			me.on('checkchange', () => {
				me.getRootNode().eachChild((child) => {
					me.checkChildrenCheckboxState(child);
				});
			});
		}

		me.viewConfig = viewConfig;
		me.columns = columns;
		me.callParent(arguments);
	},

	privates: {
		checkChildrenCheckboxState: function (node) {
			if (node.isLeaf()) {
				return false;
			}

			let checkedChild = false,
				uncheckedChild = false,
				dashedChild = false,
				checkboxDash;

			node.eachChild((child) => {
				if (this.checkChildrenCheckboxState(child)) {
					dashedChild = true;
				}

				if (child.get('checked')) {
					checkedChild = true;
				} else {
					uncheckedChild = true;
				}
			});

			checkboxDash = (checkedChild && uncheckedChild) || dashedChild;
			node.set('checkboxDash', checkboxDash);
			return checkboxDash;
		}
	}

});