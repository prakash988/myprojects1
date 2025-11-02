/**
 * ContactRowExpanderPlugin
 *
 * @author Sreeraj Rajappan
 * @since 05-01-2018
 */
Ext.define('PSAFS.view.common.component.contact.ContactRowExpanderPlugin', {

	singleton: true,

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'Ext.grid.plugin.RowExpander',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactItemOTOModel',
		'PSAFS.modelGen.contact.ContactProtocolItemOTOModel'
	],

	getContactRowExpanderPlugin: function (template) {

		var tmpl = template;

		if (Ext.isEmpty(template)) {
			//metadata
			var fContactProtocolItemOTO = PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata,
				fContactItemOTO = PSAFS.modelGen.contact.ContactItemOTOModel.metadata;

			tmpl = Ext.String
				.format(
					'<div class="expanderProtocolRecord">'
					+ '<tpl if="this.lengthOfValue({4}) &gt; 0">'
					+ '<table width="100%">'

					+ '<tpl for="{4}">'
					+ '<tr class="expanderProtocolItem"><td class="expanderProtocolOrder">{#}</td><td class="expanderProtocolDescription"><p><b>{1}:</b> {{5}}</p><p><b>{2}:</b> {{6}}</p><p><b>{8}:</b> {{9}}</p><p><b>{10}:</b> {{11}}</p><p><b>{3}:</b> {{7}}</p></td>'
					+ '</tr></tpl>' + '</table>' + '<tpl else>{0}</tpl></div>',

					PSAFS.i18n.text.contact.protocol.NO_DATA_AVAILABLE, PSAFS.i18n.text.contact.protocol.field.label.KEYWORD, PSAFS.i18n.text.contact.protocol.field.label.DESCRIPTION,
					PSAFS.i18n.text.contact.protocol.field.label.DEADLINE, fContactItemOTO.contactProtocolList.name, fContactProtocolItemOTO.keyword.name,
					fContactProtocolItemOTO.description.name, fContactProtocolItemOTO.deadline.name, PSAFS.i18n.text.contact.protocol.field.label.DECISION, fContactProtocolItemOTO.decision.name, PSAFS.i18n.text.contact.protocol.field.label.RESPONSIBILITY, fContactProtocolItemOTO.responsibility.name);
		}

		return {
			ptype: 'rowexpander',
			expandOnDblClick: false,
			rowBodyTpl: [tmpl, {
				formatDate: function (v) {

					if (Ext.isEmpty(v)) {
						return "";
					}
					var deadline = Ext.Date.parse(v, 'd.m.Y H:i:s');

					return Ext.Date.format(deadline, 'd.m.Y');
				},
				lengthOfValue: function (v) {
					if (Ext.isEmpty(v)) {
						return 0;
					}
					return v.length;
				}
			}]
		}
	}
});
