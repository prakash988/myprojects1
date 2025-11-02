/**
 * Haendler Combo
 * It allows searching for dealer after typing min 3 characters from dealer-number or dealer-name
 * Shows: dealer-number, dealer-name
 * Value: id-dealer
 * Data url: 'hdl/readHaendlerCombo.json'
 *
 * @author petr.darbujan
 * @since 18.01.2016
 */
Ext.define('HDSM.component.form.HaendlerCombo', {
	extend: 'BC.component.form.KeyValueCombo',
	alias: 'widget.hdsmHaendlerCombo',

	requires: [
		'BC.data.Store'
	],

	uses: [
		'HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel'
	],

	fieldLabel: BC.i18n.text.common.field.hdl.LABEL,
	displayField: HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel.metadata.haendlerName.name,
	valueField: HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel.metadata.idHaendler.name,
	listConfig: {
		minWidth: 200,
		emptyText: BC.i18n.text.common.msg.noMatchDataFound.TEXT
	},
	minChars: 3,
	hideTrigger: true,
	forceSelection: true,
	queryParam: 'hdlLike',
	loadingText: BC.i18n.text.common.msg.wait.TEXT,
	emptyText: BC.i18n.text.common.msg.searchDealer.TEXT,
	store: {
		type: 'bcStore',
		//url: 'haendler/readHaendlerRestrictCombo.json',
		model: 'HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel'
	},
});
