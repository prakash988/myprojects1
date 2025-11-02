/**
 * MultiSelectorTreeSearch - extends {@link BC.component.multiselector.MultiSelectorSearch}
 *
 * @author Vivek.gn
 * @since 30-06-2021
 */
Ext.define('SDBP.component.MultiSelectorTreeSearch', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.sdbpMultiSelectorTreeSearch',

	requires: [
		'Ext.grid.column.Check',
		'Ext.selection.CheckboxModel',
		'Ext.tree.Column',
		'SDBP.component.TreePanel'
	],


	updateStore: function (store, oldStore) {
		if (this.isConfiguring) {
			this.on({
				render: this.updateStore.bind(this, store, oldStore)
			});
			return;
		}

		if (!store.isTreeStore) {
			return;
		}

		let me = this,
			owner = me.owner,
			items = me.items,
			i, item, records;

		//We need find and select instance of records in "search" store but we have record instances of "owner" store - It's purpose this function.
		let identifyAndSelectRecords = function (store, records) {
			let len = records.length,
				i,
				record,
				toSelect = [];

			if (!me.destroyed) {
				for (i = 0; i < len; i++) {
					record = store.getById(records[i].getId());
					if (record) {
						toSelect.push(record);
					}
				}
				me.selectRecords(toSelect);
			}
		};

		store = Ext.data.StoreManager.lookup(me.store);

		for (i = items.length; i--;) {
			if ((item = items.getAt(i)).xtype === 'sdbpTreePanel') {
				item.setStore(store);
				item.getSelectionModel().checkOnly = true;
				break;
			}
		}

		records = me.getOwnerStore().getRange();
		if (!owner.convertSelectionRecord.$nullFn) {
			for (i = records.length; i--;) {
				records[i] = owner.convertSelectionRecord(records[i]);
			}
		}

		if (store.getRoot() && store.getRoot().hasChildNodes()) {
			identifyAndSelectRecords(store, records);
		} else {
			store.on('rootchange', function () {
				identifyAndSelectRecords(store, records);
			}, null, { single: true });
		}

		if (oldStore && oldStore.isStore) {
			oldStore.un({ load: identifyAndSelectRecords });
		}
	},

	makeDockedItems: function () {
		let dockedItems = this.callParent(),
			searchField = dockedItems.filter(function (item) {
				return item.reference === 'searchField';
			});

		if (searchField.length !== 0) {
			searchField[0].defaultBindProperty = null;
			searchField[0].modeBehavior = null;
			searchField[0].hidden = true;
		}
		return dockedItems;
	},

	makeItems: function () {
		return [{
			xtype: 'sdbpTreePanel',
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
				type: 'checkboxmodel',
				pruneRemoved: false,
				mode: 'SIMPLE',
				column: {
					xtype: 'checkcolumn',
					hidden: true
				},
			},
			listeners: {
				checkchange: function (node, checked, e, eOpts) {
					this.up().checkChange(node, checked, e, eOpts);
				}
			}
		}];
	},

	checkChange: function (node, checked, e, eOpts) {
		var owner = this.owner,
			store = owner.getStore(),
			data = store.data,
			searchGrid = this.down('[reference=searchGrid]'),
			checkedRecords = searchGrid.getChecked(),
			remove = 0,
			map = {},
			add, i, id, record;


		for (i = checkedRecords.length; i--;) {
			record = checkedRecords[i];
			id = record.id;
			map[id] = record;

			if (!data.containsKey(id)) {
				record.data.text = record.getData().customerCategoryName;
				if (record.data.leaf) {
					(add || (add = [])).push(owner.convertSearchRecord(record));
				}
			}
		}

		for (i = data.length; i--;) {
			record = data.getAt(i);

			if (!map[record.id]) {
				(remove || (remove = [])).push(record);
			}
		}

		if (add || remove) {
			data.splice(data.length, remove, add);
		}
	}
});
