/**
 * An Collection of record helper functions
 *
 * @author jakub.moravec
 * @since 11.08.2020
 */
Ext.define('HDSM.utils.Record', {
	requires: [
		'HDSM.modelGen.common.ModificableItemTOModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	singleton: true,

	/**
	 * Iterates through every(one level) object's(data) properties and if they are records, calls #getData on them and replaces record with result of getData.
	 * The function returns new object.
	 * @param {Object/Ext.data.Model} data
	 * @returns {Object}
	 */
	flattenInnerRecords: function (data) {
		var propName;
		var innerRecord;
		if (Ext.isObject(data)) {
			data = data.isModel ? data.getData() : Ext.apply({}, data);
			for (propName in data) {
				if (data.hasOwnProperty(propName)) {
					innerRecord = data[propName];
					if (Ext.isObject(innerRecord) && innerRecord.isModel) {
						data[propName] = innerRecord.getData();
					}
				}
			}
		}
		return data;
	},

	/**
	 * Data from the store supplemented by "objectState" (new, updated, deleted)
	 * An empty array if none or no changed data
	 * @param {Ext.data.Store} store - The store to get the records from
	 * @param {Boolean} [flattenInnerRecords=false] - If set to `true`, iterates through every record's properties and if they are records themselves, calls #getData on them.
	 * @param {Boolean} [includeUnchanged=false] - If set to `true`, unmodified records will bw in the result as well (with the appropriate object state).
	 * @returns {Array} - array of supplemented data in the store
	 */
	getDirtyRecords: function (store, flattenInnerRecords, includeUnchanged) {

		var me = this,
			objectState = HDSM.modelGen.common.ModificableItemTOModel.metadata.objectState.name,
			cListItemState = BC.EnumMetadata.listItemState.constants,
			records = [], rs, i = 0, len,
			appendRecord = function (record, state) {
				if (flattenInnerRecords) {
					record = me.flattenInnerRecords(record);
				}
				record[objectState] = state;
				records.push(record);
			};

		store.getData().each(function (r) {
			if (store.filterNew(r)) {
				appendRecord(r, cListItemState.INSERTED.name);
			}
			else if (store.filterUpdated(r)) {
				appendRecord(r, cListItemState.UPDATED.name);
			}
			else if (includeUnchanged) {
				appendRecord(r, cListItemState.UNCHANGED.name);
			}
		});

		rs = store.getRemovedRecords();
		len = rs && rs.length || 0;
		for (; i < len; i++) {
			appendRecord(rs[i].getData(), cListItemState.DELETED.name);
		}

		return records;
	}



});