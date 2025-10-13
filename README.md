# Customers and faces: guided enrolment

A guided capture screen that coaches the customer into a good enrolment photo before saving them.

```
1. aar files -> app/libs/
2. face.license=... in local.properties
3. open in Android Studio, run on an arm64 phone
```

Tap *Start enrolment*, follow the oval, then fill in the name and the account no. on the review panel.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).
Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.

MIT.
