FROM eclipse-temurin:21-jdk-jammy AS jdk

FROM buildpack-deps:jammy AS build
COPY --from=jdk /opt/java/openjdk /opt/java/openjdk
ENV JAVA_HOME=/opt/java/openjdk
ENV PATH=/opt/java/openjdk/bin:$PATH

WORKDIR /src
COPY .bazelversion ./
RUN set -eu; \
    version="$(cat .bazelversion)"; \
    binary="bazel-${version}-linux-x86_64"; \
    release="https://releases.bazel.build/${version}/release"; \
    cd /tmp; \
    curl -fsSLO "${release}/${binary}"; \
    curl -fsSLO "${release}/${binary}.sha256"; \
    sha256sum -c "${binary}.sha256"; \
    install "${binary}" /usr/local/bin/bazel; \
    rm "${binary}" "${binary}.sha256"

COPY . .
RUN bazel --batch build //projects/allinone:allinone_main_deploy.jar && \
    cp bazel-bin/projects/allinone/allinone_main_deploy.jar /allinone-bundle.jar

FROM batfish/allinone@sha256:54cb0ed94fd9a3c1ca0985f73e5be479e955cee9b9f6a6799b66be3364fd8e5c
COPY --from=build /allinone-bundle.jar /allinone-bundle.jar
RUN rm -rf /questions
COPY questions/ /questions/
