# %%
import firebase_admin as fb
from firebase_admin import firestore
import json
from tqdm import tqdm

cred = fb.credentials.Certificate('key.json')
default_app = fb.initialize_app(cred)
db = firestore.client()

################################################################################
# %%
with open("jsons/Business.json", "r") as f:
    data = json.load(f)

ref = db.collection('business')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/Company.json", "r") as f:
    data = json.load(f)

ref = db.collection('company')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/Conversions.json", "r") as f:
    data = json.load(f)

ref = db.collection('conversions')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/Dropdowns.json", "r") as f:
    data = json.load(f)

ref = db.collection('dropdown')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/EmissionFactors.json", "r") as f:
    data = json.load(f)

ref = db.collection('emissionFactor')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/ScopeUserData.json", "r") as f:
    data = json.load(f)

ref = db.collection('scopeUserData')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)

###############################################################################
# %%
with open("jsons/Users.json", "r") as f:
    data = json.load(f)

ref = db.collection('users')
for each in tqdm(data):
    id = each['_id']['$oid']
    del each['_id']
    ref.document(id).set(each)